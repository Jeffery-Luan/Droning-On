package drone.priorityhandler;

import drone.Drone;
import drone.Location;
import drone.deliverstrategy.MetaParcelData;

/**
 * DeliverHeavyParcelPriorityHandler

 * Handles dispatch requests for drones carrying heavy packages.
 * If the drone is currently carrying a heavy package, it returns the set priority,
 * otherwise the request is forwarded to the next handler in the responsibility chain.
 */
public class DeliverHeavyParcelPriorityHandler extends AbstractPriorityHandler{
    /**
     * Determine whether the drone is carrying a heavy package and determine the processing priority accordingly.
     *
     * @param location target location (not used in this processor)
     * @param drone drone  to be dispatched
     * @return If the drone is carrying a heavy package, return the priority of this processor;
     * otherwise pass it to the next processor in the responsibility chain
     */
    @Override
    public int canHandle(Location location,
                         Drone drone) {

        MetaParcelData parcelMetaData =
                drone.getMetaParcelDataDecoratorStrategy().getParcelMetaData();
        if (parcelMetaData != null && parcelMetaData.isHeavy()) {
            return this.priority;
        } else {
            return nextHandler.canHandle(location,drone);
        }
    }
}
