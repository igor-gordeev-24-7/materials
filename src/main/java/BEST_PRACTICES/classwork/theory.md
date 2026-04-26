Solid

```java
//S
class User {
    void save() { /* сохранение в БД */ }

    void sendEmail() { /* отправка email */ }

    void generateReport() { /* генерация отчёта */ }
}

class User {
}

class UserRepository {
    void save() { /* сохранение в БД */ }
}

class UserNotification {
    void sendEmail() { /* отправка email */ }
}

class ReportUserGenerator {
    void generateReport() { /* генерация отчёта */ }
}


//O
class AreaCalculator {
    double calculate(Object shape) {
        if (shape instanceof Circle) {
            return Math.PI * ((Circle) shape).radius * ((Circle) shape).radius;
        } else if (shape instanceof Rectangle) {
            return ((Rectangle) shape).width * ((Rectangle) shape).height;
        }
        // При добавлении Triangle — менять этот код!
        return 0;
    }
}


interface Shape {
    double getArea();
}

class Circle implements Shape {
    double radius;

    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle implements Shape {
    double base, height;

    public double getArea() {
        return base * height / 2;
    }
}

class AreaCalculator {
    double calculate(Shape shape) {
        shape.getArea();
    }
}

//l
class Rectangle {
    int width, height;

    void setWidth(int w) {
        width = w;
    }

    void setHeight(int h) {
        height = h;
    }

    int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    @Override
    void setWidth(int w) {
        this.width = w;
        this.height = w;
    }

    @Override
    void setHeight(int h) {
        this.width = h;
        this.height = h;
    }
}

Rectangle rect = new Square();
rect.setWidth(5);
rect.setHeight(10);
assert rect.getArea() = 50;

//i
interface Worker {
    void work();

    void eat();

    void sleep();
}

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}


//d
class OrderService {
    private MySqlDatabase database = new MySqlDatabase();

    void saveOrder(Order order) {
        database.save(order);  // Привязаны к MySQL!
    }
}


interface Database {
    void save(Object obj);
}

class OrderService {
    private Database database;

    OrderService(Database db) {
        this.database = db;
    }

    void saveOrder(Order order) {
        database.save(order);  // Привязаны к MySQL!
    }
}



//Singleton


public class Singleton{
    private static Singleton instance;
    
    private Singleton(){
    }
    
    public static synchronized Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }
}

```