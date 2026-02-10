package springAssignment.loosecoupling;


public class Car {
    Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
    void drive() {
        engine.start();
        System.out.println("Car running using loose coulping");
    }
}