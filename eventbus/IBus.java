package eventbus;

public interface IBus {
    public <E extends IEvent> void subscribe(Class<E> eventType, IEventSubscriber<? super E> subscriber);
    public <E extends IEvent> void unsubscribe(Class<E> eventType, IEventSubscriber<? super E> subscriber);
    public void publish(IEvent e);
}