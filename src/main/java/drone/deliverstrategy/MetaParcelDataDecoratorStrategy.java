package drone.deliverstrategy;

import drone.Drone;

/**
 * MetaParcelDataDecoratorStrategy

 * Implements the DroneDeliverParcelStrategy interface, using the decorator pattern.
 * Adds additional information such as package metadata
 * (such as weight, whether it is fragile) to the original delivery strategy.
 */
public class MetaParcelDataDecoratorStrategy implements
        DroneDeliverParcelStrategy {

    private final MetaParcelData parcelMetaData;
    private final DroneDeliverParcelStrategy  decorateStrategy;


    // Constructor
    MetaParcelDataDecoratorStrategy(MetaParcelData metadata,
                                    DroneDeliverParcelStrategy decorateStrategy) {
        this.parcelMetaData = metadata;
        this.decorateStrategy =  decorateStrategy;
    }

    public MetaParcelDataDecoratorStrategy(DroneDeliverParcelStrategy decorateStrategy) {
        this.decorateStrategy =  decorateStrategy;
        // This project will not be null, but this might occur in a business scenario
        this.parcelMetaData = null;
    }

    /**
     * Determine whether the drone can continue to move at the specified time.
     * The method of the decorated strategy is actually called.
     *
     * @param timeTick current time scale
     * @param drone target drone instance
     * @return returns true if the drone can move, otherwise returns false
     */
    @Override
    public boolean canMove(int timeTick,
                           Drone drone ) {
        return decorateStrategy.canMove(timeTick, drone);
    }

    // Getters and setters
    public MetaParcelData getParcelMetaData() {
        return parcelMetaData;
    }

    public DroneDeliverParcelStrategy getDecorateStrategy() {
        return decorateStrategy;
    }
}
