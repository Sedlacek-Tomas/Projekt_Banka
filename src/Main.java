import accounts.*;
import accounts.serialization.*;
import accountsServices.BankAccountService;
import accountsServices.IBankAccountService;
import accountsServices.decorators.BankAccountWithLoggerService;
import accountsServices.decorators.BankAccountWithLoggerWithTimeService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import currency.CurrencyExchangeService;
import di.BankModule;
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

    Injector injector = Guice.createInjector(new BankModule());
    App app = injector.getInstance(App.class);
    app.run();
}