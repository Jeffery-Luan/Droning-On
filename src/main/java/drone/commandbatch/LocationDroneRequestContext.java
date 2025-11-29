package drone.commandbatch;

import drone.Drone;
import drone.Location;

/**
 * LocationDroneRequestContext

 * Provides the context interface for drone access requests.
 * Abstract encapsulate request location and drone information.
 */
public interface LocationDroneRequestContext {
    /**
     * Get the location requested by the drone.
     *
     * @return the specific location instance requested for access
     */
    Location getLocation();

    /**
     * Get the drone that initiated the location access request.
     *
     * @return the specific drone instance requested for access to the location
     */
    Drone getDrone();
}