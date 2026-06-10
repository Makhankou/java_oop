package Event;

public interface Event {
    Long getTimeStamp();
    void process();
}
