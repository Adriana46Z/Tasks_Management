package graphicaluserinterface;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import businesslogic.TaskManagement;
import dataaccess.SerializationOperations;
import datamodel.Task;
import datamodel.Employee;
import datamodel.SimpleTask;
import datamodel.ComplexTask;
import businesslogic.Utility;


public class GUI {
    private TaskManagement taskManagement;
    private final JFrame frame;
    private final JTextArea textArea;

    public GUI() {
        taskManagement = SerializationOperations.loadData();

        frame = new JFrame("Management tasks");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(7, 1, 5, 5));

        JButton addEmployeeBtn = new JButton("Add Employee");
        JButton viewEmployeesBtn = new JButton("View Employees");
        JButton addTaskBtn = new JButton("Add Task");
        JButton viewTasksBtn = new JButton("View Tasks");
        JButton modifyTaskStatusBtn = new JButton("Modify Task Status");
        JButton saveBtn = new JButton("Save Data");
        JButton loadBtn = new JButton("Load Data");
        JButton calculateWorkDurationBtn = new JButton("Calculate Work Hours");
        JButton filterEmployeesBtn = new JButton("Employees > 40h");


        Color bColor = Color.decode("#7d33ff"); //verde inchis
        Color textColor = Color.BLACK; //culoare text

        JButton[] buttons = {
                addEmployeeBtn, viewEmployeesBtn, addTaskBtn, viewTasksBtn,
                modifyTaskStatusBtn, saveBtn, loadBtn, calculateWorkDurationBtn, filterEmployeesBtn
        };

        for (JButton button : buttons) {
            button.setBackground(bColor);
            button.setForeground(textColor);
        }

        buttonPanel.add(addEmployeeBtn);
        buttonPanel.add(viewEmployeesBtn);
        buttonPanel.add(addTaskBtn);
        buttonPanel.add(viewTasksBtn);
        buttonPanel.add(modifyTaskStatusBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(loadBtn);
        buttonPanel.add(calculateWorkDurationBtn);
        buttonPanel.add(filterEmployeesBtn);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        frame.add(buttonPanel, BorderLayout.EAST);
        frame.add(scrollPane, BorderLayout.CENTER);

        addEmployeeBtn.addActionListener(e -> addEmployee());
        viewEmployeesBtn.addActionListener(e -> viewEmployees());
        addTaskBtn.addActionListener(e -> addTask());
        viewTasksBtn.addActionListener(e -> viewTasks());
        modifyTaskStatusBtn.addActionListener(e -> modifyTaskStatus());
        saveBtn.addActionListener(e -> saveData());
        loadBtn.addActionListener(e -> loadData());
        calculateWorkDurationBtn.addActionListener(e -> calculateWorkDuration());
        filterEmployeesBtn.addActionListener(e -> filterEmployeesByWorkHours());

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                saveData();
            }
        });

        frame.setVisible(true);
    }

    public void saveData() {
        SerializationOperations.saveData(taskManagement);
        textArea.setText(" Data were saved!");
    }

    public void loadData() {
        taskManagement = SerializationOperations.loadData();
        textArea.setText(" Data were loaded!");
        viewEmployees();
        viewTasks();
    }

    private void viewEmployees() {
        StringBuilder sb = new StringBuilder(" Employee List:\n");
        if (taskManagement.getTaskMap().isEmpty()) {
            sb.append(" are not registered employees! ");
        } else {
            for (Employee employee : taskManagement.getTaskMap().keySet()) {
                sb.append(" ID: ").append(employee.getIdEmployee())
                        .append(", Name: ").append(employee.getName()).append("\n");
            }
        }
        textArea.setText(sb.toString());
    }

    private void viewTasks() {
        StringBuilder sb = new StringBuilder(" Tasks list:\n");

        for (Map.Entry<Employee, List<Task>> entry : taskManagement.getTaskMap().entrySet()) {
            sb.append("\n Employee: ").append(entry.getKey().getName())
                    .append(" (ID: ").append(entry.getKey().getIdEmployee()).append(")\n");

            if (entry.getValue().isEmpty()) {
                sb.append("     Without assigned tasks.\n");
            } else {
                for (Task task : entry.getValue()) {
                    sb.append("    Task ID: ").append(task.getIdTask())
                            .append(" - Status: ").append(task.getStatusTask())
                            .append(" - Estimated duration: ").append(task.estimateDuration()).append(" hours\n");

                    if (task instanceof SimpleTask) {
                        sb.append("        Start: ").append(task.getStartHour())
                                .append(", End: ").append(task.getEndHour()).append("\n");
                    } else if (task instanceof ComplexTask) {
                        sb.append("        Sub-task-uri:\n");
                        for (Task subTask : ((ComplexTask) task).getTasks()) {
                            sb.append("            Sub-task ID: ").append(subTask.getIdTask())
                                    .append(" - Status: ").append(subTask.getStatusTask())
                                    .append(" - Estimated duration: ").append(subTask.estimateDuration()).append(" hours\n");

                            if (subTask instanceof SimpleTask) {
                                sb.append("                Start: ").append(subTask.getStartHour())
                                        .append(", End: ").append(subTask.getEndHour()).append("\n");
                            } else if (subTask instanceof ComplexTask) {
                                sb.append("                Sub-sub-task-uri:\n");
                                for (Task subSubTask : ((ComplexTask) subTask).getTasks()) {
                                    sb.append("                   Sub-sub-task ID: ").append(subSubTask.getIdTask())
                                            .append(" - Status: ").append(subSubTask.getStatusTask())
                                            .append(" - Estimated duration: ").append(subSubTask.estimateDuration()).append(" ore\n");

                                    if (subSubTask instanceof SimpleTask) {
                                        sb.append("                        Start: ").append(subSubTask.getStartHour())
                                                .append(", End: ").append(subSubTask.getEndHour()).append("\n");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        textArea.setText(sb.toString());
    }



    private void addEmployee() {
        String name = JOptionPane.showInputDialog(frame, "Write employee's name:");
        if (name != null && !name.isBlank()) {
            Employee employee = new Employee(name);
            taskManagement.getTaskMap().put(employee, new ArrayList<>());
            textArea.setText(" Employee added: " + name);
            viewEmployees();
        }
    }

    private void addTask() {
        String[] options = {"Task Simple", "Task Complex"};
        int choice = JOptionPane.showOptionDialog(frame, "Choose the type of the task:", "Select Task",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            addSimpleTask();
        } else if (choice == 1) {
            addComplexTask();
        }
    }

    private void addSimpleTask() {
        try {
            int startHour = Integer.parseInt(JOptionPane.showInputDialog("Start hour:"));
            int endHour = Integer.parseInt(JOptionPane.showInputDialog("Finish hour:"));
            int employeeId = Integer.parseInt(JOptionPane.showInputDialog("ID Employee:"));

            Task task = new SimpleTask("Uncompleted", startHour, endHour);
            taskManagement.assignTaskToEmployee(employeeId, task);
            textArea.setText(" Simple task assigned to the employee with ID: " + employeeId);
            viewTasks();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "  Write correct values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addComplexTask() {
        try {
            int employeeId = Integer.parseInt(JOptionPane.showInputDialog("ID Employee:"));
            ComplexTask complexTask = new ComplexTask("Uncompleted");
            addSubTasks(complexTask);
            taskManagement.assignTaskToEmployee(employeeId, complexTask);
            textArea.setText(" Complex task assigned to the employee with ID: " + employeeId);
            viewTasks();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "  Write correct values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addSubTasks(ComplexTask parentTask) {
        try {
            int taskCount = Integer.parseInt(JOptionPane.showInputDialog("Number of sub-tasks:"));

            for (int i = 0; i < taskCount; i++) {
                String[] options = {"Task Simple", "Task Complex"};
                int choice = JOptionPane.showOptionDialog(frame, "Choose sub-task type:",
                        "Select Sub-Task", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                        null, options, options[0]);

                if (choice == 0) { // Task simplu
                    int startHour = Integer.parseInt(JOptionPane.showInputDialog("Start hour sub-task:"));
                    int endHour = Integer.parseInt(JOptionPane.showInputDialog("Finish hour sub-task:"));
                    parentTask.addSubTask(new SimpleTask("Uncompleted", startHour, endHour));

                } else if (choice == 1) { // Task complex
                    ComplexTask subComplexTask = new ComplexTask("Uncompleted");
                    addSubTasks(subComplexTask);
                    parentTask.addSubTask(subComplexTask);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "  Write correct values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modifyTaskStatus() {
        try {
            int employeeId = Integer.parseInt(JOptionPane.showInputDialog("ID Employee:"));
            int taskId = Integer.parseInt(JOptionPane.showInputDialog("ID Task:"));
            String newStatus = JOptionPane.showInputDialog("Write the new status:");

            if (taskManagement.modifyTaskStatus(employeeId, taskId, newStatus)) {
                JOptionPane.showMessageDialog(frame, "  Task status was updated!", "Succes", JOptionPane.INFORMATION_MESSAGE);
                viewTasks();
            } else {
                JOptionPane.showMessageDialog(frame, "  The task was not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "  Write correct values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void calculateWorkDuration() {
        try {
            int employeeId = Integer.parseInt(JOptionPane.showInputDialog("ID Employee:"));
            int totalHours = taskManagement.calculateEmployeeWorkDuration(employeeId);

            if (totalHours == -1) {
                JOptionPane.showMessageDialog(frame, " The employee doesn't exist!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                textArea.setText(" ID Employee: " + employeeId + "\n  Worked hours (just completed tasks): " + totalHours);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, " Write a correct ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filterEmployeesByWorkHours() {
        List<String> filteredList = Utility.filterAndSortEmployeesByWorkHours(taskManagement);

        if (filteredList.isEmpty()) {
            textArea.setText("No employee worked more than 40 hours.");
        } else {
            StringBuilder sb = new StringBuilder("Employees with over 40h (ascending):\n\n");
            for (String entry : filteredList) {
                sb.append(entry).append("\n");
            }
            textArea.setText(sb.toString());
        }
    }




    public static void main(String[] args) {
        new GUI();
    }
}


