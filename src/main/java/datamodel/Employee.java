package datamodel;

import businesslogic.TaskManagement;

import java.io.Serializable;
import java.util.Objects;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int idEmployee;
    private final String name;

    public Employee(String name) {
        this.idEmployee = TaskManagement.getNextEmployeeId();
        this.name = name;
    }

    public int getIdEmployee() {
        return idEmployee;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return idEmployee == employee.idEmployee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmployee);
    }

    @Override
    public String toString() {
        return "Employee [ID=" + idEmployee + ", Name=" + name + "]";
    }
}

