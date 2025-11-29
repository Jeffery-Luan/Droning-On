package drone.deliverstrategy;

import drone.Drone;
import drone.deliverstrategy.movebehavior.DroneHalfSpeedMoveBehavior;
import drone.deliverstrategy.movebehavior.DroneNormalSpeedMoveBehavior;

/**
 * DroneDeliverFragileParcelStrategy

 * Drone delivery strategy for fragile packages.
 * The drone moves at half speed when transporting fragile items and returns to normal speed after the package is unloaded.
 */
class DroneDeliverFragileParcelStrategy extends AbstractDroneDeliverParcelStrategy  {

    // Constructor - initialization strategy is half-speed movement behavior
    public DroneDeliverFragileParcelStrategy() {
        super(new DroneHalfSpeedMoveBehavior());
    }

    /**
     * Determine whether the drone can move at the specified time.
     * If the drone is no longer carrying a package (the package has been delivered or unloaded), it will return to normal speed.
     *
     * @param timeTick current time scale
     * @param drone target drone instance
     * @return returns true if the drone is allowed to move, otherwise returns false
     */
    @Override
    public boolean canMove(int timeTick,
                           Drone drone) {

        // If the drone package is empty and the current movement behavior is half speed, restore to normal speed
        if (null == drone.getParcel() &&  currentMoveBehavior instanceof DroneHalfSpeedMoveBehavior) {
            currentMoveBehavior = new DroneNormalSpeedMoveBehavior();
        }
        return currentMoveBehavior.canMove(timeTick, drone);
    }
}
