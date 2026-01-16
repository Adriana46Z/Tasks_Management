package businesslogic;

import datamodel.ComplexTask;
import datamodel.Employee;
import datamodel.SimpleTask;
import datamodel.Task;

import java.io.Serializable;
import java.util.*;

public class TaskManagement implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Map<Employee, List<Task>> taskMap = new HashMap<>();
    private static int nextEmployeeId = 1;
    private static int nextTaskId = 1;

    public Map<Employee, List<Task>> getTaskMap() {
        return taskMap;
    }

    public static int getNextEmployeeId() {
        return nextEmployeeId++;
    }

    public static int getNextTaskId() {
        return nextTaskId++;
    }

    public static void setNextIds(int lastEmployeeId, int lastTaskId) {
        nextEmployeeId = lastEmployeeId;
        nextTaskId = lastTaskId;
    }

    public static int[] getNextIds() {
        return new int[]{nextEmployeeId, nextTaskId};
    }

    public Employee findEmployeeById(int idEmployee) {
        for (Employee employee : taskMap.keySet()) {
            if (employee.getIdEmployee() == idEmployee) {
                return employee;
            }
        }
        return null;
    }

    public void assignTaskToEmployee(int idEmployee, Task task) {
        Employee employee = findEmployeeById(idEmployee);

        if (employee != null) {
            if (!taskMap.containsKey(employee)) {
                taskMap.put(employee, new ArrayList<>());
            }
            taskMap.get(employee).add(task);
        }
    }

    public boolean modifyTaskStatus(int idEmployee, int idTask, String newStatus) {
        Employee employee = findEmployeeById(idEmployee);
        if (employee != null && taskMap.containsKey(employee)) {
            List<Task> tasks = taskMap.get(employee);

            for (Task task : tasks) {
                if (task.getIdTask() == idTask && (task instanceof SimpleTask || task instanceof ComplexTask)) {
                    task.setStatusTask(newStatus);
                    return true;
                }
            }
        }
        return false;
    }

    public int calculateEmployeeWorkDuration(int idEmployee) {
        Employee employee = findEmployeeById(idEmployee);
        if (employee == null || !taskMap.containsKey(employee)) {
            return -1;
        }

        int totalHours = 0;
        for (Task task : taskMap.get(employee)) {
            if (task.getStatusTask().equalsIgnoreCase("Completed")) {
                totalHours += task.estimateDuration();
            }

            if (task instanceof ComplexTask) {
                for (Task subTask : ((ComplexTask) task).getTasks()) {
                    if (subTask.getStatusTask().equalsIgnoreCase("Completed")) {
                        totalHours += subTask.estimateDuration();
                    }
                }
            }
        }
        return totalHours;
    }
}

