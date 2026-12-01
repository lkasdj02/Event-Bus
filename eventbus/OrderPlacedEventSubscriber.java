package eventbus;

public class OrderPlacedEventSubscriber implements IEventSubscriber<OrderPlacedEvent> {

    @Override 
    public void handleEvenet(OrderPlacedEvent event) {
        String orderId = event.getOrderId();
        System.out.println(orderId);
    }
}