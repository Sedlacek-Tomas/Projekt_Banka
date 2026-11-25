package accounts;

import currency.Currency;
import person.AccountOwner;

public class SavingAccount extends BankAccount implements InterestPoint {
    public SavingAccount(String uuid, AccountOwner accountOwner, String accountNumber, Currency currency) {
        super(uuid, accountOwner, accountNumber, currency);
    }

    private static final float INTEREST_RATE = 0.05f;

    public SavingAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, Currency currency) {
        super(uuid, accountOwner, accountNumber, balance, currency);
    }



    @Override
    public void calculateInterest() {
        double interest = getBalance() * INTEREST_RATE;
        double newBalance = getBalance() + interest;

        super.setBalance(newBalance);
    }
}
