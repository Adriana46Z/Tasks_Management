package dataaccess;

import java.io.*;
import businesslogic.TaskManagement;

public class SerializationOperations {
    private static final String FILE_NAME = "task_management.ser";

    public static void saveData(TaskManagement taskManagement) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(taskManagement);
            oos.writeObject(TaskManagement.getNextIds());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static TaskManagement loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            TaskManagement taskManagement = (TaskManagement) ois.readObject();
            int[] ids = (int[]) ois.readObject();
            TaskManagement.setNextIds(ids[0], ids[1]);
            return taskManagement;
        } catch (FileNotFoundException e) {
            return new TaskManagement();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new TaskManagement();
        }
    }
}

