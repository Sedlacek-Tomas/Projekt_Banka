package accounts;

import currency.Currency;
import person.AccountOwner;

public class SavingAccount extends BankAccount {
    public SavingAccount(String uuid, AccountOwner accountOwner, String accountNumber, Currency currency) {
        super(uuid, accountOwner, accountNumber, currency);
    }

    public SavingAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, Currency currency) {
        super(uuid, accountOwner, accountNumber, balance, currency);
    }


}
