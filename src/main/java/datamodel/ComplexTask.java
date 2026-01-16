package datamodel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class ComplexTask extends Task implements Serializable {
    private final List<Task> subTasks = new ArrayList<>();

    public ComplexTask(String statusTask) {
        super(statusTask);
    }

    public void addSubTask(Task task) {
        subTasks.add(task);
    }

    public List<Task> getTasks() {
        return subTasks;
    }

    public void deleteTask(Task task) {
        subTasks.remove(task);
    }

    @Override
    public int estimateDuration() {
        int totalDuration = 0;
        for (Task subTask : subTasks) {
            totalDuration += subTask.estimateDuration();
        }
        return totalDuration;
    }

    @Override
    public String toString() {
        return "ComplexTask{ID=" + getIdTask() +
                ", Status=" + getStatusTask() +
                ", SubTasks=" + subTasks.size() + "}";
    }
}

