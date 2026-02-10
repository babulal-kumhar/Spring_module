package springAssignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import springAssignment.springdi.Car;

@SpringBootApplication
public class AssignmentApplication {
    public static void main(String[] args) {
        ApplicationContext ctx =
                SpringApplication.run(AssignmentApplication.class, args);

        Car car = ctx.getBean(Car.class);
        car.drive();
    }
}
