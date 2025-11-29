package drone.deliverstrategy.movebehavior;

import drone.Drone;

/**
 * DroneNormalSpeedMoveBehavior

 * The implementation class of the drone's normal speed movement behavior.
 * No additional restrictions, allowing the drone to continue moving at normal speed at any time.
 */
public class DroneNormalSpeedMoveBehavior implements DroneMoveBehavior{
    /**
     * Determine whether the drone is allowed to move at a specified time.
     * <p>
     * This implementation always allows movement.
     *
     * @param timeTick current time scale
     * @param drone target drone instance
     * @return always returns true, indicating that the drone can move normally
     */
    @Override
    public boolean canMove(int timeTick,
                           Drone drone) {
        return true;
    }
}
