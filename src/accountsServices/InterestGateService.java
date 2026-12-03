package accountsServices;

import accounts.BankAccount;
import accounts.SavingAccount;
import accounts.StudentAccount;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import transfer.DepositTransferService;
import transfer.TransferTransferService;

import java.util.ArrayList;
import java.util.List;


public class InterestGateService {
    @Inject
    @Named("plain")
    private IBankAccountService bankAccountService;

    @Inject
    private DepositTransferService depositTransferService;

    @Inject
    private CalculateInterestService calculateInterestService;

    private List<BankAccount> savingAccounts = new ArrayList<>();

    public void getSavingAcc() {
        savingAccounts.clear();
        for (BankAccount bankAcc : bankAccountService.getBankAccounts()) {
            if (bankAcc instanceof SavingAccount) {
                savingAccounts.add(bankAcc);
            }
        }
    }

    public void addInterest() {
        this.getSavingAcc();
        for (BankAccount acc : this.savingAccounts) {
            depositTransferService.deposit(acc, calculateInterestService.calculateInterest(acc));
        }


    }
}