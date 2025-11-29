package drone.deliverstrategy.movebehavior;

import drone.Drone;

/**
 * DroneHalfSpeedMoveBehavior

 * Drone half-speed movement behavior implementation class.
 * This behavior mode allows the drone to move once every timeTick to achieve a half-speed effect.
 */
public class DroneHalfSpeedMoveBehavior implements DroneMoveBehavior{
    // used to alternately control the movement state
    private boolean isLastTickMove;

    // constructor - Initialize the drone to a non-moving state.
    public DroneHalfSpeedMoveBehavior() {
        resetStatus();
    }

    // Reset the movement state and set the drone to not moving.
    public void resetStatus() {
        this.isLastTickMove = false;
    }

    // Change the moving state to alternate between moving and stopping.
    public void changeStatus() {
        this.isLastTickMove = !this.isLastTickMove;
    }

    /**
     * Determine whether the drone is allowed to move at a specified time.
     * Implement the logic of moving every other time tick.
     *
     * @param timeTick For interface consistency
     * @param drone Drones that need to be managed for movement
     * @return Returns true if the drone is allowed to move at this moment, otherwise returns false
     */
    @Override
    public boolean canMove(int timeTick,
                           Drone drone) {
        boolean currentStatus = this.isLastTickMove;
        changeStatus();
        return currentStatus;
    }
}
