package eventbus;

public class OrderPlacedEventSubscriber implements IEventSubscriber<OrderPlacedEvent> {

    @Override 
    public void handleEvenet(OrderPlacedEvent event) {
        String orderId = event.getOrderId();
        String userId = event.getUserId();
        double total = event.getTotal();
        System.out.println(orderId);
        System.out.println(userId);
        System.out.println(total);
    }
}