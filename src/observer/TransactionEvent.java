package observer;

import accounts.BankAccount;
import transaction.TransactionType;
import transfer.WithdrawTransferService;

public record TransactionEvent(
        TransactionType type,
        BankAccount account,
        double amount,
        double newBalance
) {
}
