package BEST_PRACTICES.classwork.task1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<String>();
        Employee employee = new Employee("Alex", 1300.0, tasks);

        Calculate calculatePay = new Calculate();
        System.out.println(calculatePay.calculatePay(employee));

        EmployeeRepository employeeRepository = new EmployeeRepository();
        employeeRepository.saveToDatabase(employee);

        GenerateReport generateReport = new GenerateReport();
        System.out.println(generateReport.generateReport(employee));

        SendPayslip sendPayslip = new SendPayslip();
        sendPayslip.sendPayslip(employee);
    }
}
