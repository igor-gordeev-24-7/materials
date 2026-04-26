package HW.Exeptions.task4;


public class Person {
    int age;

    public Person(int age) {
        this.age = age;
    }

    public static void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Не корректный возраст");
        }
    }

    public static void main (String[] args) {
        setAge(161);
    }
}
