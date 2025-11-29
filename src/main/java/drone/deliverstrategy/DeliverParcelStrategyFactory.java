package drone.deliverstrategy;

import drone.Parcel;

// Set it to be visible to the package
/**
 * DeliverParcelStrategyFactory

 * Factory class,
 * used to create corresponding parcel delivery strategies based on the characteristics of the package (such as fragility and weight).
 * This class uses the factory pattern to centrally manage and generate different strategy instances, which is convenient for subsequent expansion and maintenance.
 */
public class DeliverParcelStrategyFactory {
    private DeliverParcelStrategyFactory(){
    }

    /**
     * Create a decorator strategy instance with metadata based on the package attributes.
     *
     * @param parcel used to determine whether the package is fragile
     * @param isParcelHeavy whether the package is heavy
     * @return the decorator strategy instance returned based on the package attributes
     */
    public static MetaParcelDataDecoratorStrategy creatMetaParcelDataDecoratorStrategy(Parcel parcel, boolean isParcelHeavy) {

        DroneDeliverParcelStrategy baseStrategy;

        // Choose the corresponding strategy based on whether the package is fragile
        if (parcel.isFragile()) {
             baseStrategy = new DroneDeliverFragileParcelStrategy();
        }
        // If there are other package behavior patterns or movement strategies,
        // they can be added additionally without affecting the source code
        // else if () {}
        else {
            baseStrategy =  new DroneDeliverGeneralParcelStrategy();
        }

        // Create package metadata
        MetaParcelData metaParceldata = new MetaParcelData(isParcelHeavy,parcel.isFragile());

        // Returns a strategy decorator instance with metadata
        return new MetaParcelDataDecoratorStrategy(metaParceldata,
                baseStrategy);


    }
}
