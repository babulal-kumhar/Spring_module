package springAssignment.tightcoupling;

class Car {
    Engine engine = new Engine();

    void drive() {
        engine.start();
        System.out.println("Car running using tight coupling");
    }
}

class Engine {
    void start() {
        System.out.println("Engine started");
    }
}
public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}