package accounts;

import accountsServices.AccountNumberGeneratorService;
import person.AccountOwner;

import java.util.UUID;

public class CurrentAccountFactory {
    private final AccountNumberGeneratorService accountNumberGeneratorService;
    public CurrentAccountFactory(AccountNumberGeneratorService accountNumberGeneratorService)
    {
        this.accountNumberGeneratorService = accountNumberGeneratorService;
    }

    public CurrentAccount createCurrentAccount(AccountOwner accountOwner, double balance)
    {

        String uuid = UUID.randomUUID().toString();
        String accountNumber = accountNumberGeneratorService.generate();

        return new CurrentAccount(uuid, accountOwner, accountNumber, balance);
    }
}
