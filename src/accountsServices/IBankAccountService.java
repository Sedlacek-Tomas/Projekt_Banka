package accountsServices;

import accounts.BankAccount;
import person.AccountOwner;

import currency.Currency;
import java.util.List;

public interface IBankAccountService {
    BankAccount createCurrentBankAccount(AccountOwner accountOwner, double balance, Currency currency);

    BankAccount createSavingBankAccount(AccountOwner accountOwner, double balance, Currency currency);

    BankAccount createStudentBankAccount(AccountOwner accountOwner, String school, double balance, Currency currency);

    BankAccount createBusinessBankAccount(AccountOwner accountOwner, double balance, Currency currency);

    List<BankAccount> getBankAccounts();
}
