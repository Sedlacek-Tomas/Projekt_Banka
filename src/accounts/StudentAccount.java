package accounts;

import currency.Currency;
import person.AccountOwner;

public class StudentAccount extends BankAccount{

    private String schoolName;
    public StudentAccount(String uuid, AccountOwner accountOwner, String accountNumber, String schoolName, Currency currency) {
        this(uuid, accountOwner, accountNumber, 0, schoolName, currency);
    }

    public StudentAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, String schoolName, Currency currency) {
        super(uuid, accountOwner, accountNumber, balance, currency);

        this.schoolName = schoolName;

    }


    public String getSchoolName() {
        return schoolName;
    }
}
