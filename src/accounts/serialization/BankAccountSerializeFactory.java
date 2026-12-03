package accounts.serialization;

import accounts.BankAccount;
import com.google.inject.Inject;

public class BankAccountSerializeFactory {
    @Inject
    private BankAccountSerialize bankAccountSerialize;


    public BankAccountSerialize createBankAccountSerialize(BankAccount bankAccount) {
        BankAccountSerialize bankAccountSerialize = new BankAccountSerialize();

        bankAccountSerialize.accountNumber = bankAccount.getAccountNumber();

        return bankAccountSerialize;
    }
}
