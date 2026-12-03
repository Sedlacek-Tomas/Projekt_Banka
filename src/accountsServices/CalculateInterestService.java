package accountsServices;

import accounts.BankAccount;
import accounts.SavingAccount;

public class CalculateInterestService {
    private static final float INTEREST_RATE = 0.04f;
    private static final float TAX_RATE = 0.15f;

    public double calculateInterest(BankAccount account) {

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }


        // Výpočet hrubého úroku
        double interest = account.getBalance() * INTEREST_RATE;

        // Výpočet daně z úroku
        double tax = interest * TAX_RATE;

        // Částka, která se skutečně připíše na účet
        return interest - tax;
    }

}
