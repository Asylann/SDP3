package adapters;

import uber.Uber;
import uber.transports.Helicopter;

public class HelicopterAdapter implements Uber{
    private final Helicopter helicopter;

    public HelicopterAdapter(Helicopter helicopter) {
        this.helicopter = helicopter;
    }

    public void goToDest(String dest) {
        helicopter.flyTo(dest);
    }
}
