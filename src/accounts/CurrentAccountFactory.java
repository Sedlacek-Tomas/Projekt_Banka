package accounts;

import accountsServices.AccountNumberGeneratorService;
import com.google.inject.Inject;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class CurrentAccountFactory {
    @Inject
    private AccountNumberGeneratorService accountNumberGeneratorService;

    public CurrentAccount createCurrentAccount(AccountOwner accountOwner, double balance, Currency currency)
    {

        String uuid = UUID.randomUUID().toString();
        String accountNumber = this.accountNumberGeneratorService.generate();

        return new CurrentAccount(uuid, accountOwner, accountNumber, balance, currency);
    }
}
