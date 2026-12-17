package observer;

import accounts.BankAccount;
import com.google.inject.Inject;
import transaction.TransactionType;
import transfer.DepositTransferService;
import transfer.TransferTransferService;
import transfer.WithdrawTransferService;

import java.util.ArrayList;
import java.util.List;


public class TransferService implements Subject<TransactionEvent> {
    @Inject WithdrawTransferService withdrawTransferService;
    @Inject DepositTransferService depositTransferService;
    @Inject
    TransferTransferService transferTransferService;


    private List<Observer<TransactionEvent>> observers = new ArrayList<>();
    @Override
    public void subscribe(Observer<TransactionEvent> observer)
    {
        observers.add(observer);
    }
    @Override
    public void unsubscribe(Observer<TransactionEvent> observer)
    {
        observers.remove(observer);
    }
    @Override
    public void notifyObservers(TransactionEvent event)
    {
        for(Observer<TransactionEvent> observer : observers)
        {
            observer.update(event);
        }
    }
    public void withdraw(BankAccount account, double amount)
    {
        withdrawTransferService.withdraw(account, amount);
        notifyObservers(new TransactionEvent(TransactionType.WITHDRAW, account, amount, account.getBalance()));
    }
    public void deposit(BankAccount account, double amount)
    {
        depositTransferService.deposit(account, amount);
        notifyObservers(new TransactionEvent(TransactionType.DEPOSIT, account, amount, account.getBalance()));
    }
    public void transfer(BankAccount sourceAccount, BankAccount targetAccount, double amount)
    {
        transferTransferService.transfer(sourceAccount, targetAccount, amount);
        notifyObservers(new TransactionEvent(TransactionType.TRANSFER, sourceAccount, amount, sourceAccount.getBalance()));
        notifyObservers(new TransactionEvent(TransactionType.TRANSFER, targetAccount, amount, targetAccount.getBalance()));
    }

}
