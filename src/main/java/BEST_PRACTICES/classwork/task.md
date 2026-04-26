### Задача, Разбей класс на несколько по принципу единственной ответственности.

```java
class Employee {
    private String name;
    private double salary;
    private List<String> tasks = new ArrayList<>();

    public double calculatePay() {
        double tax = salary * 0.13;
        double bonus = tasks.size() > 5 ? salary * 0.1 : 0;
        return salary - tax + bonus;
    }

    public void saveToDatabase() {
        System.out.println("INSERT INTO employees VALUES ('" + name + "', " + salary + ")");
    }

    public String generateReport() {
        return "Employee: " + name + ", Salary: " + salary + ", Tasks: " + tasks.size();
    }

    public void sendPayslip() {
        System.out.println("Sending payslip to " + name);
    }
}


```