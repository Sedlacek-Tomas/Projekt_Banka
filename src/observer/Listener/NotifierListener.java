package observer.Listener;

import com.google.inject.Inject;
import notifier.ConsoleNotifierService;
import observer.Observer;
import observer.TransactionEvent;

public class NotifierListener implements Observer<TransactionEvent> {
    @Inject
    ConsoleNotifierService notifier;
    @Override
    public void update(TransactionEvent event)
    {
        notifier.notify(event.type().toString());
        notifier.notify(event.account().toString());
        notifier.notify();
        notifier.notify();
    }
}
