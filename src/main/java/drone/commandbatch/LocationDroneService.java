package drone.commandbatch;

/**
 * LocationDroneService

 * Defines the service interface for processing drone location access requests.
 * Provides the function of checking the location occupancy status and authorizing drones to access specified locations.
 */
public interface LocationDroneService {
    /**
     * Check if the specified location is empty
     *
     * @param context contains the context object of the location to be checked and the drone
     * @return Returns true if the location is empty (i.e. not occupied by other drones), otherwise returns false
     */
    boolean isEmptyLocation(LocationDroneRequestContext context);

    /**
     * Grants the specified drone access to a specific location.
     *
     * @param context contains the context object of the location to be authorized and the target drone
     */
    void grantDroneAccessLocation(LocationDroneRequestContext context);
}
