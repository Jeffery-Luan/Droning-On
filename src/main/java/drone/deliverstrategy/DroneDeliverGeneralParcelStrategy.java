package drone.deliverstrategy;

import drone.Drone;
import drone.deliverstrategy.movebehavior.DroneNormalSpeedMoveBehavior;

/**
 * DroneDeliverGeneralParcelStrategy

 * Indicates the default strategy used by the drone when delivering general packages.
 * Move at normal speed without additional behavior restrictions.
 */
public class DroneDeliverGeneralParcelStrategy
        extends AbstractDroneDeliverParcelStrategy {

    // constructor
    public DroneDeliverGeneralParcelStrategy() {
        this.currentMoveBehavior = new DroneNormalSpeedMoveBehavior();
    }

    /**
     * Determine whether the drone can move at the specified time.
     * Use normal speed movement behavior to make a judgment.
     *
     * @param timeTick
     * @param drone
     * @return Returns true if the drone is allowed to move, otherwise returns false
     */
    @Override
    public boolean canMove(int timeTick,
                           Drone drone) {
        return currentMoveBehavior.canMove(timeTick, drone);
    }
}
