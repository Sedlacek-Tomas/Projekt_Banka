package observer.Listener;

import observer.Observer;
import observer.TransactionEvent;

public class TransactionLogListener implements Observer<TransactionEvent> {
    @Override
    public void update(TransactionEvent event)
    {
        IO.println(event.type());
        IO.println(event.account());
        IO.println(event.amount());
        IO.println(event.newBalance());
    }
}
