package drone.deliverstrategy;

import drone.Drone;
import drone.deliverstrategy.movebehavior.DroneMoveBehavior;
import drone.deliverstrategy.movebehavior.DroneNormalSpeedMoveBehavior;

/**
 * AbstractDroneDeliverParcelStrategy

 * Abstract strategy class, implements the DroneDeliverParcelStrategy interface,
 * Provides basic drone delivery behavior logic encapsulation to facilitate the expansion of multiple mobile behavior modes.
 */
// There may be many similar logics that only change behaviors in the future
public abstract class AbstractDroneDeliverParcelStrategy implements DroneDeliverParcelStrategy {

    protected DroneMoveBehavior currentMoveBehavior;

    // constructor - initializes to normal speed movement behavior.
    public AbstractDroneDeliverParcelStrategy() {
        // In fact, a behavior pattern for stopping movement can be added
        this.currentMoveBehavior = new DroneNormalSpeedMoveBehavior();
    }

    // constructor - allows to specify specific drone movement behavior.
    public AbstractDroneDeliverParcelStrategy(DroneMoveBehavior moveBehavior) {
        this.currentMoveBehavior = moveBehavior;
    }

    /**
     * Abstract method, specifically determines whether the drone can move at a given time scale.
     *
     * @param timeTick current time scale
     * @param drone target drone instance
     * @return returns true if movement is allowed, otherwise returns false
     */
    @Override
    public abstract boolean canMove(int timeTick,
                                    Drone drone);
}
