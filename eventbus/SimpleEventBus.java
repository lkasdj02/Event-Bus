package eventbus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SimpleEventBus implements IBus {
    private final Map<Class<? extends IEvent>, List<IEventSubscriber<?>>> subscribers = new HashMap<>();

    @Override
    public <E extends IEvent> void subscribe(Class<E> eventType, IEventSubscriber<? super E> subscriber) {
        Objects.requireNonNull(eventType, "eventType must not be null");
        Objects.requireNonNull(subscriber, "subscriber must not be null");

        List<IEventSubscriber<?>> list = subscribers.computeIfAbsent(eventType, k -> new ArrayList<>());
        if (!list.contains(subscriber)) {
            list.add(subscriber);
        }
    }

    @Override
    public <E extends IEvent> void unsubscribe(Class<E> eventType, IEventSubscriber<? super E> subscriber) {
        List<IEventSubscriber<?>> list = subscribers.get(eventType);
        if (list != null) {
            list.remove(subscriber);
            if (list.isEmpty()) {
                subscribers.remove(eventType);
            }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void publish(IEvent event) {
        Objects.requireNonNull(event, "event must not be null");

        List<IEventSubscriber<?>> snapshot;
        synchronized (subscribers) {
            List<IEventSubscriber<?>> current = subscribers.get(event.getClass());
            if (current == null || current.isEmpty()) {
                return;
            }
            snapshot = new ArrayList<>(current);
        }

        for (IEventSubscriber<?> rawSubscriber : snapshot) {
            IEventSubscriber<IEvent> subscriber = (IEventSubscriber<IEvent>) rawSubscriber;
            subscriber.handleEvenet(event);
        }
    }
}