package drone.priorityhandler;

import drone.Drone;
import drone.Location;

/**
 * DroneDispatchPriorityHandler

 * Defines the interface of the drone dispatch priority handler.
 * Each handler determines the processing priority of a specific dispatch request by implementing this interface,
 * and forms a responsibility chain pattern to implement step-by-step processing of requests.
 */
public interface DroneDispatchPriorityHandler {
    /**
     * Determine whether the current processor can handle the given location and drone dispatch request.
     *
     * @param targetLocation target location
     * @param drone drone instance to be dispatched
     * @return If it can be processed, return the priority corresponding to this processor; otherwise, pass it to the next processor
     */
    int canHandle(Location targetLocation, Drone drone);
    void setNextHandler(DroneDispatchPriorityHandler nextHandler);
    int getPriority();
    void setPriority(int priority);
}

