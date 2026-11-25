package di;

import accounts.*;
import accounts.serialization.*;
import accountsServices.AccountNumberGeneratorService;
import accountsServices.BankAccountService;
import accountsServices.IBankAccountService;
import accountsServices.decorators.BankAccountWithLoggerService;
import accountsServices.decorators.BankAccountWithLoggerWithTimeService;
import currency.CurrencyExchangeService;
import notifier.ConsoleNotifierService;
import notifier.EmailNotifierService;
import notifier.NotifierService;
import person.AccountOwnerFactory;
import person.personServices.AccountOwnerService;
import transaction.TransactionFactory;
import transfer.*;

public class Container {
    AccountOwnerFactory accountOwnerFactory = new AccountOwnerFactory();

    public AccountNumberGeneratorService accountNumberGeneratorService = new AccountNumberGeneratorService();

    BusinessAccountFactory businessAccountFactory = new BusinessAccountFactory(accountNumberGeneratorService);
    CurrentAccountFactory currentAccountFactory = new CurrentAccountFactory(accountNumberGeneratorService);
    SavingAccountFactory savingAccountFactory = new SavingAccountFactory(accountNumberGeneratorService);
    StudentAccountFactory studentAccountFactory = new StudentAccountFactory(accountNumberGeneratorService);


    public AccountOwnerService accountOwnerService = new AccountOwnerService(accountOwnerFactory);

    public IBankAccountService bankAccountService = new BankAccountService(businessAccountFactory, currentAccountFactory, savingAccountFactory, studentAccountFactory);

    public IBankAccountService bankAccountWithLoggerService = new BankAccountWithLoggerService(bankAccountService);

    public IBankAccountService bankAccountWithLoggerWithTimeService = new BankAccountWithLoggerWithTimeService(bankAccountService);

    public IBankAccountService bankAccountWithLoggerAndTimeLoggerService = new BankAccountWithLoggerService(bankAccountWithLoggerWithTimeService);

    public ConsoleNotifierService consoleNotifierService = new ConsoleNotifierService();
    public EmailNotifierService emailNotifierService = new EmailNotifierService();

    public CurrencyExchangeService currencyExchangeService = new CurrencyExchangeService();

    public TransactionFactory transactionFactory = new TransactionFactory();

    public TransferLoggerService transferLoggerService = new TransferLoggerService();


    public GetWithdrawLimitService getWithdrawLimitService = new GetWithdrawLimitService();

    public DepositTransferService depositTransferService =
            new DepositTransferService(transferLoggerService, transactionFactory);

    public TransferTransferService transferTransferService =
            new TransferTransferService(transferLoggerService, transactionFactory, getWithdrawLimitService);

    public WithdrawTransferService withdrawTransferService =
            new WithdrawTransferService(transferLoggerService, transactionFactory, getWithdrawLimitService);

    public BankAccountSerialize bankAccountSerialize = new BankAccountSerialize();
    public BankAccountSerializeFactory bankAccountSerializeFactory = new BankAccountSerializeFactory(bankAccountSerialize);
    public BankAccountSerializer bankAccountJacksonSerializer = new BankAccountJacksonSerializer(bankAccountSerializeFactory);
    public BankAccountSerializer bankAccountGsonSerializer = new BankAccountGsonSerializer(bankAccountSerializeFactory);











}
