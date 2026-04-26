package BEST_PRACTICES.classwork.task1;

public class GenerateReport {
    public String generateReport(Employee employee) {
        return "Employee: " + employee.getName() + ", Salary: " + employee.getSalary() + ", Tasks: " + employee.getTasks().size();
    }
}
