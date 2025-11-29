package drone.priorityhandler;

import drone.Drone;
import drone.Location;

/**
 * AbstractPriorityHandler

 * Abstract base class for drone scheduling priority handlers, using the chain of responsibility model.
 * Provides common properties and methods for processing nodes in the chain, such as setting the next handler and processing priority.
 */
public abstract class AbstractPriorityHandler implements DroneDispatchPriorityHandler{

    protected DroneDispatchPriorityHandler nextHandler;
    protected int priority;  // the smaller the value, the higher the priority

    public AbstractPriorityHandler() {
        this.nextHandler = null;
        this.priority = 0;
    }

    /**
     * Determine whether the current processor can handle the request for the given location and drone.
     * The specific logic is implemented by the subclass.
     *
     * @param location target location
     * @param drone drone to be scheduled
     * @return If it can be processed, return the priority, otherwise pass it to the next processor
     */
    @Override
    public abstract int canHandle(Location location,
                                  Drone drone);

    @Override
    public void setNextHandler(DroneDispatchPriorityHandler nextHandler) {
        this.nextHandler = nextHandler;
    }


    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public void setPriority(int priority) {
        this.priority = priority;
    }
}
