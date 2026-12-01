package eventbus;

public interface IEventSubscriber<E extends IEvent> {
    public void handleEvenet(E event);
}