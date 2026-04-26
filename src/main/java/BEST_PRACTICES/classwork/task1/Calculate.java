package BEST_PRACTICES.classwork.task1;

public class Calculate {

    private static final double TAX_RATE = 0.14;
    private static final int BONUS_TASK_SIZE = 5;
    private static final double BONUS_RATE = 0.1;


    public double calculatePay(Employee employee) {
        double employeeSalary = employee.getSalary();
        double tax = employeeSalary * TAX_RATE;
        double bonus = employee.getTasks().size() > BONUS_TASK_SIZE ? employeeSalary * BONUS_RATE : 0;
        return employeeSalary - tax + bonus;
    }
}
