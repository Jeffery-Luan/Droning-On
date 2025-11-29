package drone.priorityhandler;

import drone.Drone;
import drone.Location;

/**
 * DefaultPriorityHandler

 * Default priority handler for drone scheduling.
 * Use this handler to return to the default priority when all specific processing conditions are not met.
 */
public class DefaultPriorityHandler extends AbstractPriorityHandler {
    /**
     * Process requests for any location and drone, and return the default priority.
     *
     * @param location target location (not used in this processor)
     * @param drone drone instance to be scheduled (not used in this processor)
     * @return the default priority of the current processor
     */
    @Override
    public int canHandle(Location location,
                         Drone drone) {
        return this.priority;
    }
}
