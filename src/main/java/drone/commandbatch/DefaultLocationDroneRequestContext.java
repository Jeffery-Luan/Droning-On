package drone.commandbatch;

import drone.Drone;
import drone.Location;

import java.util.Objects;

/**
 * DefaultLocationDroneRequestContext

 * Provides a default implementation of the LocationDroneRequestContext interface.
 * Encapsulates specific drone and location objects.
 */
public class DefaultLocationDroneRequestContext implements
        LocationDroneRequestContext {
    private Location location;
    private Drone drone;

    // Constructor - create a request context containing the specified location and drone
    public DefaultLocationDroneRequestContext(Location location, Drone drone){
        this.location = location;
        this.drone = drone;
    }

    /**
     * getters & setters
     */
    @Override
    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    @Override
    public Drone getDrone() {
        return drone;
    }

    public void setDrone(Drone drone) {
        this.drone = drone;
    }

    /**
     * Determine whether two request contexts are equal.

     * @param object The object to be compared
     * @return Returns true if the two objects have the same drone and position; otherwise returns false
     */
    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (object == null || getClass() != object.getClass())
            return false;
        DefaultLocationDroneRequestContext
                that =
                (DefaultLocationDroneRequestContext) object;
        return Objects.equals(location, that.location) &&
                Objects.equals(drone, that.drone);
    }

    /**
     * Generates a hash code for this context object.
     *
     * @return A hash code calculated based on the location and the drone
     */
    @Override
    public int hashCode() {
        return Objects.hash(location, drone);
    }
}
