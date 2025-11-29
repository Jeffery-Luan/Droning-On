package drone.deliverstrategy;

import drone.Drone;

// The absence of public is to ensure consistent visibility
// within the package (package access level).
public interface DroneDeliverParcelStrategy {
    boolean canMove(int timeTick, Drone drone);
}
