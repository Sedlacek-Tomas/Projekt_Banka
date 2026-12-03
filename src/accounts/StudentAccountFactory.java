package accounts;

import accountsServices.AccountNumberGeneratorService;
import com.google.inject.Inject;
import di.Container;
import person.AccountOwner;

import currency.Currency;
import java.util.UUID;

public class StudentAccountFactory {
    @Inject
    private AccountNumberGeneratorService accountNumberGeneratorService;


    public StudentAccount createStudentAccount(AccountOwner accountOwner, String schoolName, double balance, Currency currency)
    {

        String uuid = UUID.randomUUID().toString();
        String accountNumber = this.accountNumberGeneratorService.generate();


        return new StudentAccount(uuid, accountOwner, accountNumber, balance, schoolName, currency);
    }
}
