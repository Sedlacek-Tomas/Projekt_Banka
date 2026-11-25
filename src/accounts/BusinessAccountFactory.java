package accounts;

import accountsServices.AccountNumberGeneratorService;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class BusinessAccountFactory {
    private final AccountNumberGeneratorService accountNumberGeneratorService;
    public BusinessAccountFactory(AccountNumberGeneratorService accountNumberGeneratorService)
    {
        this.accountNumberGeneratorService = accountNumberGeneratorService;
    }

    public BusinessAccount createBusinessAccount(AccountOwner accountOwner, double balance, Currency currency)
    {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = accountNumberGeneratorService.generate();

        return new BusinessAccount(uuid, accountOwner, accountNumber, balance, currency);
    }

}
