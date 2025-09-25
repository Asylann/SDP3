package adapters;

import uber.transports.Car;
import uber.Uber;

public class CarAdapter implements Uber {
    private final Car car;

    public CarAdapter(Car car) {
        this.car = car;
    }

    public void goToDest(String dest) {
        car.driveTo(dest);
    }
}
