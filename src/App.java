import eventbus.IBus;
import eventbus.OrderPlacedEvent;
import eventbus.OrderPlacedEventSubscriber;
import eventbus.SimpleEventBus;

public class App {
    public static void main(String[] args) throws Exception {
        // Inizializzazione dell'event bus 
        IBus bus = new SimpleEventBus();

        // Inizializzazione di un concrete subscriber 
        OrderPlacedEventSubscriber s = new OrderPlacedEventSubscriber();
        
        // Sottoscrizione di s all'event bus
        bus.subscribe(OrderPlacedEvent.class, s);
        
        bus.publish(new OrderPlacedEvent("1", "user_24", 45));
    }
}
