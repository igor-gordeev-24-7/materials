package HW.Exeptions.task2;

public class Task2 {
    public static double safeDivide(double a, double b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Деление на ноль не возможно");
            }
            return a / b;
        } catch (ArithmeticException e) {
            System.err.println("Ошибка: " + e.getMessage());
            return Double.NaN;
        }

    }

    public static void main(String[] args) {
        System.out.println(safeDivide(5, 0));
    }
}
