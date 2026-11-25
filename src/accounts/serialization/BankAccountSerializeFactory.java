package accounts.serialization;

import accounts.BankAccount;

public class BankAccountSerializeFactory {
    private final BankAccountSerialize bankAccountSerialize;

    public BankAccountSerializeFactory(BankAccountSerialize bankAccountSerialize)
    {
        this.bankAccountSerialize = bankAccountSerialize;
    }

    public BankAccountSerialize createBankAccountSerialize(BankAccount bankAccount) {
        BankAccountSerialize bankAccountSerialize = new BankAccountSerialize();

        bankAccountSerialize.accountNumber = bankAccount.getAccountNumber();

        return bankAccountSerialize;
    }
}
