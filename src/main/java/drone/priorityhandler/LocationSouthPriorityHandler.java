package drone.priorityhandler;

import drone.Drone;
import drone.Location;
import drone.Suburb;

/**
 * LocationSouthPriorityHandler

 * Handles the dispatch request of the drone located south of the target location.
 * If the drone is currently located south of the target location, it returns the set priority;
 * otherwise, it forwards the request to the next handler in the responsibility chain.
 */
class LocationSouthPriorityHandler extends AbstractPriorityHandler{
    /**
     * Determine whether the drone is located south of the target location and determine the processing priority accordingly.
     *
     * @param location target location
     * @param drone drone instance to be dispatched
     * @return If the drone is located south of the target location, return the priority of this processor;
     * otherwise, pass it to the next processor in the responsibility chain
     */
    @Override
    public int canHandle(Location location,
                         Drone drone) {
        Location southLocation = location.getRoad(Suburb.Direction.SOUTH);
        if (drone.getLocation() != null && drone.getLocation().equals(southLocation)) {
            return this.priority;
        } else {
            return nextHandler.canHandle(location,drone);
        }
    }
}
