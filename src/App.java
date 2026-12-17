import accounts.*;
import accounts.serialization.*;
import accountsServices.IBankAccountService;
import accountsServices.InterestGateService;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import currency.CurrencyExchangeService;
import notifier.ConsoleNotifierService;
import observer.Listener.LargeTransactionListener;
import observer.Listener.NotifierListener;
import observer.Listener.TransactionLogListener;
import observer.TransactionEvent;
import observer.TransferService;
import person.AccountOwner;
import person.personServices.AccountOwnerService;
import transaction.TransactionType;
import transfer.TransferLoggerService;
import transfer.DepositTransferService;
import transfer.TransferTransferService;
import transfer.WithdrawTransferService;
import com.coreoz.wisp.Scheduler;
import com.coreoz.wisp.schedule.Schedules;
import java.time.Duration;

import static currency.Currency.CZK;
import static currency.Currency.EUR;
import static currency.Currency.USD;

import currency.Currency;
public class App {

    @Inject
    private AccountOwnerService accountOwnerService;

    @Inject
    private ConsoleNotifierService consoleNotifierService;

    @Inject
    private CurrencyExchangeService currencyExchangeService;

    @Inject
    BankAccountSerializer bankAccountJacksonSerializer;

    @Inject
    BankAccountSerializer bankAccountGsonSerializer;

    @Inject
    DepositTransferService depositTransferService;

    @Inject
    WithdrawTransferService withdrawTransferService;

    @Inject
    TransferTransferService transferTransferService;

    @Inject
    TransferLoggerService transferLoggerService;

    @Inject
    InterestGateService interestGateService;

    @Inject
    @Named("plain")
    private IBankAccountService bankAccountService;

    @Inject
    @Named("logger")
    private IBankAccountService bankAccountWithLoggerService;

    @Inject
    @Named("time")
    private IBankAccountService bankAccountWithLoggerWithTimeService;

    @Inject
    @Named("loggerAndTime")
    private IBankAccountService bankAccountWithLoggerAndTimeLoggerService;

    @Inject
    private TransferService transferService;


    public void run()
    {
        AccountOwner accountOwner = this.accountOwnerService.createAccountOwner("Tomas", "Sedlacek");

        accountOwner.setLastName("Pokorny");

        IBankAccountService bankAccountService = this.bankAccountService;
        IBankAccountService bankAccountWithLoggerService = this.bankAccountWithLoggerService;
        IBankAccountService bankAccountWithLoggerWithTimeService = this.bankAccountWithLoggerWithTimeService;
        IBankAccountService bankAccountWithLoggerAndTimeLoggerService = this.bankAccountWithLoggerAndTimeLoggerService;

        CurrencyExchangeService currencyExchangeService = this.currencyExchangeService;

        ConsoleNotifierService notifierService = this.consoleNotifierService;
        TransferLoggerService transferLoggerService = this.transferLoggerService;

        DepositTransferService depositTransferService = this.depositTransferService;
        WithdrawTransferService withdrawTransferService = this.withdrawTransferService;
        TransferTransferService transferTransferService = this.transferTransferService;


        TransferService transferService = this.transferService;
        transferService.subscribe(new TransactionLogListener());
        transferService.subscribe(new LargeTransactionListener(100));
        transferService.subscribe(new NotifierListener());

        notifierService.notify("ORIGINAL");
        BankAccount bankAccount = this.bankAccountService.createCurrentBankAccount(accountOwner, 500, CZK);
        notifierService.notify("======");
        notifierService.notify("LOGGER");
        BankAccount studentAccount = this.bankAccountService.createStudentBankAccount(accountOwner, "DELTA", 500, EUR);
        notifierService.notify("======");
        notifierService.notify("TIME");
        BankAccount savingAccount = this.bankAccountService.createSavingBankAccount(accountOwner, 500, USD);
        notifierService.notify("======");
        notifierService.notify("ALL");
        BankAccount businessAccount = this.bankAccountService.createBusinessBankAccount(accountOwner, 500, CZK);
        notifierService.notify("======");


        for (BankAccount account: bankAccountService.getBankAccounts()){
            if(account instanceof  StudentAccount) {
                StudentAccount stdAccount = (StudentAccount) account;
                IO.println("school: " + stdAccount.getSchoolName());
            }
        }

        notifierService.notify("Simulace převodů.");

        notifierService.notify("Stav účtů před převody.");
        notifierService.notify("studentAccount.");
        printBalance(studentAccount, currencyExchangeService);
        notifierService.notify("businessAccount.");
        printBalance(businessAccount, currencyExchangeService);

        transferTransferService.transfer(studentAccount, businessAccount, 500);
        //transferService.transfer(studentAccount, businessAccount, 500);

        notifierService.notify("Stav účtů po převodech.");

        notifierService.notify("studentAccount.");
        printBalance(studentAccount, currencyExchangeService);
        notifierService.notify("businessAccount.");
        printBalance(businessAccount, currencyExchangeService);

        transferTransferService.transfer(businessAccount, studentAccount, 500);

        notifierService.notify("Stav účtů po převodech.");

        notifierService.notify("studentAccount.");
        printBalance(studentAccount, currencyExchangeService);
        notifierService.notify("businessAccount.");
        printBalance(businessAccount, currencyExchangeService);

        notifierService.notify("Vložení a vybrání z účtů.");
        withdrawTransferService.withdraw(businessAccount, 100);
        depositTransferService.deposit(studentAccount, 167);

        notifierService.notify("Výpis historie");
        transferLoggerService.printAllTransactions();

        notifierService.notify("XmlSerializace");
        BankAccountSerializer bankAccountJacksonSerializer = this.bankAccountJacksonSerializer;
        String bankAccountXml = bankAccountJacksonSerializer.serialize(bankAccount);
        String bankAccountXmlAll = bankAccountJacksonSerializer.serializeAll(bankAccountService.getBankAccounts());

        IO.println(bankAccountXml);
        IO.println(bankAccountXmlAll);

        notifierService.notify("JSONSerializace");
        BankAccountSerializer bankAccountJSONSerializer = this.bankAccountGsonSerializer;
        String bankAccountJSON = bankAccountJSONSerializer.serialize(bankAccount);
        String bankAccountJSONlAll = bankAccountJSONSerializer.serializeAll(bankAccountService.getBankAccounts());

        IO.println(bankAccountJSON);
        IO.println(bankAccountJSONlAll);

        notifierService.notify("Převody");

        double convertedAmount = currencyExchangeService.convert(
                500,
                Currency.EUR,
                Currency.USD
        );

        IO.println("500 EUR = " + convertedAmount + " USD");

        transferTransferService.transfer(
                studentAccount,
                businessAccount,
                100
        );


        Scheduler scheduler = new Scheduler();

        scheduler.schedule(
                "Saving account interest",
                () -> {
                    interestGateService.addInterest();

                    notifierService.notify("Úrok byl připsán na účet.");

                    printBalance(savingAccount, currencyExchangeService);
                },
                Schedules.afterInitialDelay(
                        Schedules.fixedDelaySchedule(Duration.ofSeconds(60)),
                        Duration.ZERO
                )
        );

    }

    private static void printBalance(BankAccount bankAccount, CurrencyExchangeService currencyExchangeService) {

        double balance = bankAccount.getBalance();
        Currency accountCurrency = bankAccount.getCurrency();

        double convertedBalance = currencyExchangeService.convert(
                balance,
                accountCurrency,
                Currency.USD
        );

        IO.println("Zůstatek: " + balance + " " + accountCurrency);
        IO.println("Přepočet na USD: " + convertedBalance + " USD");
    }
}
