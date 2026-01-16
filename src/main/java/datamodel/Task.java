package datamodel;

import businesslogic.TaskManagement;

import java.io.Serializable;

public abstract sealed class Task implements Serializable permits SimpleTask, ComplexTask {
    private static final long serialVersionUID = 1L;
    private final int idTask;
    private String statusTask;

    public Task(String statusTask) {
        this.idTask = TaskManagement.getNextTaskId();
        this.statusTask = statusTask;
    }

    public int getIdTask() {
        return idTask;
    }

    public String getStatusTask() {
        return statusTask;
    }

    public void setStatusTask(String statusTask) {
        this.statusTask = statusTask;
    }

    public abstract int estimateDuration();

    public int getStartHour() {
        return -1;
    }

    public int getEndHour() {
        return -1;
    }

    public String toString() {
        return "Task ID: " + idTask + ", Status: " + statusTask;
    }
}

