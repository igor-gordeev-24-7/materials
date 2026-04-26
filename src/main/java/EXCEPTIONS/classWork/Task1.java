package EXCEPTIONS.classWork;

public class Task1 {
    public static void validatePassword(String pass) {
        boolean haveNum =  pass.chars().anyMatch(Character::isDigit);

        if (pass.length() < 8) {
            throw new WeakPasswordException("Пароль не может быть короче 8 символов");
        }

        if (!haveNum) {
            throw new WeakPasswordException("Пароль должен содержать хотя бы 1 цифру");
        }
        System.out.println("Пароль корректный");
    }
}
