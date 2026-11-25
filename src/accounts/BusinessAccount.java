package accounts;

import currency.Currency;
import person.AccountOwner;

public class BusinessAccount extends BankAccount{
    public BusinessAccount(String uuid, AccountOwner accountOwner, String accountNumber, Currency currency) {
        super(uuid, accountOwner, accountNumber, currency);
    }

    public BusinessAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, Currency currency) {
        super(uuid, accountOwner, accountNumber, balance, currency);
    }
}
