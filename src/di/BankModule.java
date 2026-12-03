package di;

import accounts.serialization.BankAccountGsonSerializer;
import accounts.serialization.BankAccountSerialize;
import accounts.serialization.BankAccountSerializer;
import accountsServices.BankAccountService;
import accountsServices.IBankAccountService;
import accountsServices.decorators.BankAccountWithLoggerService;
import accountsServices.decorators.BankAccountWithLoggerWithTimeService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.name.Named;
import com.google.inject.name.Names;
import notifier.ConsoleNotifierService;
import notifier.EmailNotifierService;
import notifier.NotifierService;

public class BankModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(NotifierService.class).to(ConsoleNotifierService.class);
        bind(BankAccountSerializer.class).to(BankAccountGsonSerializer.class);

        bind(IBankAccountService.class)
                .annotatedWith(Names.named("plain"))
                .to(BankAccountService.class);
    }

    @Provides
    @Named("logger")
    IBankAccountService bankAccountWithLoggerService(@Named("plain") IBankAccountService plain) {
        return new BankAccountWithLoggerService(plain);
    }

    @Provides
    @Named("time")
    IBankAccountService bankAccountWithTimeLoggerService(@Named("plain") IBankAccountService plain) {
        return new BankAccountWithLoggerWithTimeService(plain);
    }

    @Provides
    @Named("loggerAndTime")
    IBankAccountService bankAccountWithLoggerAndTimeLoggerService(@Named("time") IBankAccountService time) {
        return new BankAccountWithLoggerService(time);
    }



}
