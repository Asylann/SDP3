package adapters;

import uber.Uber;
import uber.transports.Helicopter;

// And there we need Adapters to connect Our transports with interface
public class HelicopterAdapter implements Uber{
    // Helicopter field responsible for existing a real transport
    private final Helicopter helicopter;

    // constructor
    public HelicopterAdapter(Helicopter helicopter) {
        this.helicopter = helicopter;
    }

    // and the main method that call Helicopter flyTo method and be satisfied for interface
    public void goToDest(String dest) {
        helicopter.flyTo(dest);
    }
}
