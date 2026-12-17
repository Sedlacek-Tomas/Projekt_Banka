package observer.Listener;

import observer.Observer;
import observer.TransactionEvent;

public class LargeTransactionListener implements Observer<TransactionEvent> {
    private double limit;
    public LargeTransactionListener(double limit)
    {
        this.limit=limit;
    }
    @Override
    public void update(TransactionEvent event)
    {
        IO.println(event.type());
        IO.println(event.account());
        IO.println(String.valueOf(event.amount()));
        IO.println(String.valueOf(event.newBalance()));
        IO.println(limit);
    }
}
