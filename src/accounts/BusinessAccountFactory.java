package accounts;

import accountsServices.AccountNumberGeneratorService;
import com.google.inject.Inject;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class BusinessAccountFactory {
    @Inject
    private AccountNumberGeneratorService accountNumberGeneratorService;

    public BusinessAccount createBusinessAccount(AccountOwner accountOwner, double balance, Currency currency)
    {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = this.accountNumberGeneratorService.generate();

        return new BusinessAccount(uuid, accountOwner, accountNumber, balance, currency);
    }

}
