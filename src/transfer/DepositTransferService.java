package transfer;

import accounts.BankAccount;
import accounts.StudentAccount;
import di.Container;
import notifier.ConsoleNotifierService;
import transaction.TransactionFactory;
import transaction.TransactionStatus;
import transaction.TransactionType;

public class DepositTransferService {
    private static final double STUDENT_ACCOUNT_DEPOSIT_BONUS = 0.005;
    private final TransferLoggerService transferLoggerService;
    private final TransactionFactory transactionFactory;

    public DepositTransferService(
            TransferLoggerService transferLoggerService,
            TransactionFactory transactionFactory) {

        this.transferLoggerService = transferLoggerService;
        this.transactionFactory = transactionFactory;
    }

    public void deposit(BankAccount bankAccount, double amount){
        double newBalance = bankAccount.getBalance() + amount;

        if(bankAccount instanceof StudentAccount) {
            double depositBonus = amount * STUDENT_ACCOUNT_DEPOSIT_BONUS;

            newBalance += depositBonus;
        }

        bankAccount.setBalance(newBalance);

        transferLoggerService.log(transactionFactory.createTransaction(null, bankAccount.getAccountNumber(), amount, TransactionType.DEPOSIT, TransactionStatus.SUCCESS));
    }
}
