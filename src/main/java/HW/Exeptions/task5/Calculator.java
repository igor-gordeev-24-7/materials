package HW.Exeptions.task5;

//    5 Калькулятор с исключениями
//    Напиши калькулятор, который поддерживает основные операции и выбрасывает исключения при делении на ноль и при передаче некорректной операции.

import BEST_PRACTICES.classwork.task1.Calculate;

public class Calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b){
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new DivisionByZeroException("Ошибка - деление на ноль");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator.divide(10.0, 1);
    }
}
