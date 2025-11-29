package drone.commandbatch;

/**
 * DefaultLocationDroneService

 * Provides a default implementation of the LocationDroneService interface.
 * Responsible for determining whether the location is occupied and authorizing the drone to access the specified location.
 */
public class DefaultLocationDroneService implements LocationDroneService {

    /**
     * Check if the specified location is empty (i.e. not occupied by any drone).
     *
     * @param context contains the context of the location to be checked
     * @return Returns true if the location is not occupied, otherwise returns false
     */
    @Override
    public boolean isEmptyLocation(LocationDroneRequestContext context) {
        return null == context.getLocation().drone;
    }

    /**
     * Authorize the drone to access the specified location.
     *
     * @param context contains the context of the location to be authorized and the drone information
     */
    @Override
    public void grantDroneAccessLocation(LocationDroneRequestContext context) {
        context.getDrone().grantAccess(context.getLocation());
    }
}