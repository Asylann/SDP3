package adapters;

import uber.transports.Boat;
import uber.Uber;

public class BoatAdapter implements Uber{
    private final Boat boat;

    public BoatAdapter(Boat boat) {
        this.boat = boat;
    }

    public void goToDest(String dest) {
        boat.sailTo(dest);
    }
}
