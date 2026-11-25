package accounts;

import accountsServices.AccountNumberGeneratorService;
import di.Container;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class SavingAccountFactory {
    private final AccountNumberGeneratorService accountNumberGeneratorService;
    public SavingAccountFactory(AccountNumberGeneratorService accountNumberGeneratorService)
    {
        this.accountNumberGeneratorService = accountNumberGeneratorService;
    }

    public SavingAccount createSavingAccount (AccountOwner accountOwner, double balance, Currency currency)
    {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = accountNumberGeneratorService.generate();

        return new SavingAccount(uuid, accountOwner, accountNumber, balance, currency);
    }
}
