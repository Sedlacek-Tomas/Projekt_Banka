import accounts.*;
import accounts.serialization.*;
import accountsServices.BankAccountService;
import accountsServices.IBankAccountService;
import accountsServices.decorators.BankAccountWithLoggerService;
import accountsServices.decorators.BankAccountWithLoggerWithTimeService;
import currency.CurrencyExchangeService;
import di.Container;
import di.ContainerFactory;
import notifier.ConsoleNotifierService;
import person.AccountOwner;
import person.AccountOwnerFactory;
import transfer.TransferLoggerService;
import transfer.DepositTransferService;
import transfer.TransferTransferService;
import transfer.WithdrawTransferService;

import static currency.Currency.CZK;
import static currency.Currency.EUR;
import static currency.Currency.USD;
import static currency.Currency.GBP;

import currency.Currency;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    ContainerFactory containerFactory = new ContainerFactory();
    Container container = containerFactory.createContainer();

    AccountOwner accountOwner = container.accountOwnerService.createAccountOwner("Tomas", "Sedlacek");
    accountOwner.setLastName("Pokorny");

    IBankAccountService bankAccountService = container.bankAccountService;
    IBankAccountService bankAccountWithLoggerService = container.bankAccountWithLoggerService;
    IBankAccountService bankAccountWithLoggerWithTimeService = container.bankAccountWithLoggerWithTimeService;
    IBankAccountService bankAccountWithLoggerAndTimeLoggerService = container.bankAccountWithLoggerAndTimeLoggerService;

    CurrencyExchangeService currencyExchangeService = container.currencyExchangeService;

    ConsoleNotifierService notifierService = container.consoleNotifierService;
    TransferLoggerService transferLoggerService = container.transferLoggerService;

    DepositTransferService depositTransferService = container.depositTransferService;
    WithdrawTransferService withdrawTransferService = container.withdrawTransferService;
    TransferTransferService transferTransferService = container.transferTransferService;

    notifierService.notify("ORIGINAL");
    BankAccount bankAccount = container.bankAccountService.createCurrentBankAccount(accountOwner, 500, CZK);
    notifierService.notify("======");
    notifierService.notify("LOGGER");
    BankAccount studentAccount = container.bankAccountService.createStudentBankAccount(accountOwner, "DELTA", 500, EUR);
    notifierService.notify("======");
    notifierService.notify("TIME");
    BankAccount savingAccount = container.bankAccountService.createSavingBankAccount(accountOwner, 500, USD);
    notifierService.notify("======");
    notifierService.notify("ALL");
    BankAccount businessAccount = container.bankAccountService.createBusinessBankAccount(accountOwner, 500, CZK);
    notifierService.notify("======");


    for (BankAccount account: bankAccountService.getBankAccounts()){
        if(account instanceof InterestPoint) {
            ((InterestPoint)account).calculateInterest();
        }
    }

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
    BankAccountSerializer bankAccountJacksonSerializer = container.bankAccountJacksonSerializer;
    String bankAccountXml = bankAccountJacksonSerializer.serialize(bankAccount);
    String bankAccountXmlAll = bankAccountJacksonSerializer.serializeAll(bankAccountService.getBankAccounts());

    IO.println(bankAccountXml);
    IO.println(bankAccountXmlAll);

    notifierService.notify("JSONSerializace");
    BankAccountSerializer bankAccountJSONSerializer = container.bankAccountGsonSerializer;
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
