package eventbus;

import java.time.Instant;

public interface IEvent {
    Instant occurredAt();  
}