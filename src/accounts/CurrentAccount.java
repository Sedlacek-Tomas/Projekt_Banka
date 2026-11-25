package accounts;

import currency.Currency;
import person.AccountOwner;

public class CurrentAccount extends BankAccount{
    public CurrentAccount(String uuid, AccountOwner accountOwner, String accountNumber, Currency currency) {
        super(uuid, accountOwner, accountNumber, currency);
    }

    public CurrentAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, Currency currency) {
        super(uuid, accountOwner, accountNumber, balance, currency);
    }
}
