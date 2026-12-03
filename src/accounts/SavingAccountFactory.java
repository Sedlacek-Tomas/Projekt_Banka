package accounts;

import accountsServices.AccountNumberGeneratorService;
import com.google.inject.Inject;
import di.Container;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class SavingAccountFactory {
    @Inject
    private AccountNumberGeneratorService accountNumberGeneratorService;

    public SavingAccount createSavingAccount (AccountOwner accountOwner, double balance, Currency currency)
    {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = this.accountNumberGeneratorService.generate();

        return new SavingAccount(uuid, accountOwner, accountNumber, balance, currency);
    }
}
