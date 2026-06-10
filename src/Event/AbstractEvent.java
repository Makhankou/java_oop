package Event;

import java.sql.Timestamp;

public class AbstractEvent implements Event{
    protected Long createdTimestamp;
    protected String id;

    public AbstractEvent(String id) {
        this.createdTimestamp = new Timestamp(System.currentTimeMillis()).getTime();
        this.id = id;
    }

    @Override
    public Long getTimeStamp() {
        return this.createdTimestamp;
    }

    @Override
    public void process() {

    }
}
