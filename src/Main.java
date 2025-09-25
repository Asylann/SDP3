import adapters.BoatAdapter;
import adapters.CarAdapter;
import adapters.HelicopterAdapter;
import uber.transports.Car;
import uber.transports.Helicopter;
import uber.transports.Boat;
import uber.Uber;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Helicopter helicopter = new Helicopter();
        Boat boat = new Boat();

        // usage of adapters
        Uber carAdapter = new CarAdapter(car);
        Uber heliAdapter = new HelicopterAdapter(helicopter);
        Uber boatAdapter = new BoatAdapter(boat);

        // list of adapters that responsible for goToDest
        List<Uber> transports = Arrays.asList(carAdapter, heliAdapter, boatAdapter);

        Scanner scanner = new Scanner(System.in);
        String dest= scanner.next();
        System.out.println("Request: go to "+dest);
        for (Uber transport : transports) {
            transport.goToDest(dest);
        }
    }
}
