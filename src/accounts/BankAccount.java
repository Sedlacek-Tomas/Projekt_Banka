package accounts;

import currency.Currency;
import di.Container;
import notifier.ConsoleNotifierService;
import notifier.NotifierService;
import person.AccountOwner;

import java.util.UUID;

public abstract class BankAccount {

    private final String uuid;

    private final AccountOwner accountOwner;

    private final String accountNumber;

    private double balance;
    private final Currency currency;

    public BankAccount(String uuid, AccountOwner accountOwner, String accountNumber, Currency currency) {
        this.uuid = uuid;
        this.accountOwner = accountOwner;
        this.accountNumber = accountNumber;
        this.balance = 0;
        this.currency = currency;
    }

    public Currency getCurrency() {
        return currency;
    }

    public BankAccount(String uuid, AccountOwner accountOwner, String accountNumber, double balance, Currency currency) {
        this(uuid, accountOwner, accountNumber, currency);

        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

}
