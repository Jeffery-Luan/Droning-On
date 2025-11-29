package drone.deliverstrategy.movebehavior;

import drone.Drone;

/**
 * DroneMoveBehavior

 * Defines the interface for drone movement behavior.
 * Different implementation classes can provide different movement logic, such as normal speed, half speed, pause, etc.
 */
public interface DroneMoveBehavior {
    /**
     * Determine whether the drone is allowed to move at the specified timeTick.
     *
     * @param timeTick current time scale
     * @param drone target drone instance
     * @return If the drone is allowed to move at the current timeTick, it returns true, otherwise it returns false
     */
    boolean canMove(int timeTick, Drone drone);
}
