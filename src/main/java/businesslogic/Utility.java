package businesslogic;

import datamodel.Employee;
import java.util.*;

public class Utility {

    public static List<String> filterAndSortEmployeesByWorkHours(TaskManagement taskManagement) {
        List<Employee> filteredEmployees = new ArrayList<>();

        //verific care sunt angajatii ce au mai mult de 40 de ore lucrate si ii adaug intr un ArrayList
        for (Employee e : taskManagement.getTaskMap().keySet()) {
            int hours = taskManagement.calculateEmployeeWorkDuration(e.getIdEmployee());
            if (hours > 40) {
                filteredEmployees.add(e);
            }
        }

        // Sortez crescator anagajatii cu >40 de ore lucrate
        Collections.sort(filteredEmployees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                int h1 = taskManagement.calculateEmployeeWorkDuration(e1.getIdEmployee());
                int h2 = taskManagement.calculateEmployeeWorkDuration(e2.getIdEmployee());
                return h1 - h2;
            }
        });

        //pastrez rezultatul cu numele si orele lucrate, dupa ordonare
        List<String> result = new ArrayList<>();
        for (Employee e : filteredEmployees) {
            int hours = taskManagement.calculateEmployeeWorkDuration(e.getIdEmployee());
            result.add(e.getName() + " - " + hours + " hours");
        }

        return result;
    }
}

