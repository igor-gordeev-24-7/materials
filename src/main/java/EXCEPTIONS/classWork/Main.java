package EXCEPTIONS.classWork;

public class Main {
    public static void main(String[] args) {
        try {
            Task1.validatePassword("123asfcxaa");
        } catch (WeakPasswordException exception) {
            System.out.println("Пароль ошибочный " + "123asfcxaa, Ошибка: " + exception.getMessage());
        }

        try {
            Task1.validatePassword("фвыафыаasfcxaa");
        } catch (WeakPasswordException exception) {
            System.out.println("Пароль ошибочный " + "фвыафыаasfcxaa, Ошибка: " + exception.getMessage());
        }

        try {
            Task1.validatePassword("ыаыаыа");
        } catch (WeakPasswordException exception) {
            System.out.println("Пароль ошибочный " + "ыаыаыа, Ошибка: " + exception.getMessage());
        }
    }
}
