package BEST_PRACTICES.classwork.task1;

public class EmployeeRepository {
    public void saveToDatabase(Employee employee) {
        System.out.println("INSERT INTO employees VALUES ('" + employee.getName() + "', " + employee.getSalary() + ")");
    }
}
