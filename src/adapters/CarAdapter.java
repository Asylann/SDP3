package adapters;

import uber.transports.Car;
import uber.Uber;

// And there we need Adapters to connect Our transports with interface
public class CarAdapter implements Uber {
    // Car field responsible for existing a real transport
    private final Car car;

    // constructor
    public CarAdapter(Car car) {
        this.car = car;
    }

    // and the main method that call Car driveTo method and be satisfied for interface
    public void goToDest(String dest) {
        car.driveTo(dest);
    }
}
