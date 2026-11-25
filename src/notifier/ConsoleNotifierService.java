package notifier;

public class ConsoleNotifierService implements NotifierService {
    public ConsoleNotifierService()
    {

    }

    @Override
    public void notify(String message){
        IO.println("CONSOLE: " + message);
    }
}
