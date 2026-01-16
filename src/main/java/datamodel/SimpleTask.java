package datamodel;

import java.io.Serializable;

public final class SimpleTask extends Task implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int startHour;
    private final int endHour;

    public SimpleTask(String statusTask, int startHour, int endHour) {
        super(statusTask);
        this.startHour = startHour;
        this.endHour = endHour;
    }

    @Override
    public int estimateDuration() {
        return endHour - startHour;
    }

    @Override
    public int getStartHour() {
        return startHour;
    }

    @Override
    public int getEndHour() {
        return endHour;
    }

    @Override
    public String toString() {
        return "SimpleTask{ID=" + getIdTask() +
                ", Status=" + getStatusTask() +
                ", StartHour=" + startHour +
                ", EndHour=" + endHour + "}";
    }
}

