package eventbus;

import java.time.Instant;

public class OrderPlacedEvent implements IEvent {
    private String orderId; 
    private String userId; 
    private double total;
    private Instant occuredInstant;

    public OrderPlacedEvent(String _orderId, String _userId, double _total) {
        orderId = _orderId;
        userId = _userId;
        total = _total;
        occuredInstant = Instant.now();
    }
    
    @Override
    public Instant occurredAt() {
        return occuredInstant;
    }

    public String getOrderId() {
        return this.orderId;
    }    

    public String getUserId() {
        return this.userId;
    }

    public double getTotal() {
        return this.total;
    }
}