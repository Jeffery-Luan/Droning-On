package drone.priorityhandler;

import drone.Drone;
import drone.Location;
import drone.deliverstrategy.MetaParcelData;

/**
 * DeliverFragileParcelPriorityHandler

 * Handles dispatch requests for drones carrying fragile packages.
 * If the package currently carried by the drone is a fragile item,
 * the set priority is returned, otherwise the request is handed over to the next handler in the responsibility chain.
 */
public class DeliverFragileParcelPriorityHandler extends AbstractPriorityHandler {
    /**
     * Determine whether the drone is carrying a fragile package and determine the processing priority accordingly.
     *
     * @param location target location (not used in this processor)
     * @param drone drone to be dispatched
     * @return If the drone carries a fragile package, return the priority of this processor;
     * otherwise pass it to the next processor in the responsibility chain
     */
    @Override
    public int canHandle(Location location,
                         Drone drone) {

        MetaParcelData parcelMetaData =
                drone.getMetaParcelDataDecoratorStrategy().getParcelMetaData();
        if (parcelMetaData != null && parcelMetaData.isFragile()) {
            return this.priority;
        } else {
            return nextHandler.canHandle(location,drone);
        }
    }
}
