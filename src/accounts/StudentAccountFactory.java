package accounts;

import accountsServices.AccountNumberGeneratorService;
import di.Container;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class StudentAccountFactory {
    private AccountNumberGeneratorService accountNumberGeneratorService;

    public StudentAccountFactory(AccountNumberGeneratorService accountNumberGeneratorService)
    {
        this.accountNumberGeneratorService = accountNumberGeneratorService;
    }

    public StudentAccount createStudentAccount(AccountOwner accountOwner, String schoolName, double balance, Currency currency)
    {

        String uuid = UUID.randomUUID().toString();
        String accountNumber = accountNumberGeneratorService.generate();


        return new StudentAccount(uuid, accountOwner, accountNumber, balance, schoolName, currency);
    }
}
