package adapters;

import uber.transports.Boat;
import uber.Uber;

// And there we need Adapters to connect Our transports with interface
public class BoatAdapter implements Uber{
    // Boat field responsible for existing a real transport
    private final Boat boat;

    // constructor
    public BoatAdapter(Boat boat) {
        this.boat = boat;
    }

    // and the main method that call Boat sailTo method and be satisfied for interface
    public void goToDest(String dest) {
        // calling the transport method
        boat.sailTo(dest);
    }
}
