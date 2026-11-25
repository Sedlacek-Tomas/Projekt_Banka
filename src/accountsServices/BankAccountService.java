package accountsServices;

import accounts.*;
import person.AccountOwner;

import java.util.ArrayList;
import currency.Currency;
import java.util.List;

public class BankAccountService implements IBankAccountService {
    BusinessAccountFactory businessAccountFactory;
    CurrentAccountFactory currentAccountFactory;
    SavingAccountFactory savingAccountFactory;
    StudentAccountFactory studentAccountFactory;

    public BankAccountService(BusinessAccountFactory businessAccountFactory, CurrentAccountFactory currentAccountFactory, SavingAccountFactory savingAccountFactory, StudentAccountFactory studentAccountFactory)
    {
        this.businessAccountFactory = businessAccountFactory;
        this.currentAccountFactory = currentAccountFactory;
        this.savingAccountFactory = savingAccountFactory;
        this.studentAccountFactory = studentAccountFactory;
    }

    private List<BankAccount> bankAccounts = new ArrayList<>();

    @Override
    public BankAccount createCurrentBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount currentAccount = currentAccountFactory.createCurrentAccount(accountOwner, balance, currency);
        this.bankAccounts.add(currentAccount);

        return currentAccount;
    }

    @Override
    public BankAccount createSavingBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount savingAccount = savingAccountFactory.createSavingAccount(accountOwner, balance, currency);
        this.bankAccounts.add(savingAccount);

        return savingAccount;
    }

    @Override
    public BankAccount createStudentBankAccount(AccountOwner accountOwner, String school, double balance, Currency currency) {
        BankAccount studentAccount = studentAccountFactory.createStudentAccount(accountOwner, school, balance, currency);
        this.bankAccounts.add(studentAccount);

        return studentAccount;
    }

    @Override
    public BankAccount createBusinessBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount businessAccount = businessAccountFactory.createBusinessAccount(accountOwner, balance, currency);
        this.bankAccounts.add(businessAccount);

        return businessAccount;
    }

    @Override
    public List<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

}
