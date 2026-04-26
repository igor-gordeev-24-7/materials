package BEST_PRACTICES.classwork.task1;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private double salary;
    private List<String> tasks = new ArrayList<>();

    public Employee(String name, double salary, List<String> tasks) {
        this.name = name;
        this.salary = salary;
        this.tasks = tasks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<String> getTasks() {
        return tasks;
    }

    public void setTasks(List<String> tasks) {
        this.tasks = tasks;
    }
}
