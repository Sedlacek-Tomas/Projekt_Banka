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

    //public IBankAccountService bankAccountService = new BankAccountService(businessAccountFactory, currentAccountFactory, savingAccountFactory, studentAccountFactory);

    //public IBankAccountService bankAccountWithLoggerService = new BankAccountWithLoggerService(bankAccountService);

    //public IBankAccountService bankAccountWithLoggerWithTimeService = new BankAccountWithLoggerWithTimeService(bankAccountService);

    //public IBankAccountService bankAccountWithLoggerAndTimeLoggerService = new BankAccountWithLoggerService(bankAccountWithLoggerWithTimeService);











}
