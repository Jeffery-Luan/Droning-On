package drone.priorityhandler;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DroneDispatchPriorityHandlerFactory

 * Factory class for drone dispatch priority handler.
 * Provides methods for creating handlers in the chain of responsibility,
 * which can be flexibly created through default configuration or custom configuration.
 */
public class DroneDispatchPriorityHandlerFactory {


    // It is merely for the default order of the Project.
    // What is not necessary can be removed in the future logic
    public static final String CONFIG_PRIORITY_ORDER
            = "DELIVER_FRAGILE_PARCEL DELIVER_HEAVY_PARCEL LOCATION_AT_SOUTH DEFAULT_PRIORITY";

    private DroneDispatchPriorityHandlerFactory(){
    }

    /**
     * Convert the configuration order in string form to an enumeration list of processor types.
     *
     * @param configPriorityOrder Configuration priority order string list
     * @return Enumeration list of processor types
     */
    public static List<DroneDispatchPriorityHandlerType>configOrderTOHandlerOrder(List<String> configPriorityOrder ) {
        return configPriorityOrder.stream()
                .map(DroneDispatchPriorityHandlerType::valueOf)
                .collect(Collectors.toList());
    }


    // It is merely for the default order of the Project.
    // In the future, a customized priority order can be passed in through
    // configuration files or other means
    /**
     * Create a default configured chain of responsibility handler.
     *
     * @return the default chain of responsibility start handler instance
     */
    public static DroneDispatchPriorityHandler createPriorityChain() {
        List<String> configPriorityOrder = Arrays.asList(CONFIG_PRIORITY_ORDER.split(" "));
        return createPriorityChainFromStrings(configPriorityOrder);
    }

    /**
     * Create a chain of responsibility handler based on a string list.
     *
     * @param configPriorityOrder A string list of priority order
     * @return The starting handler instance of the chain of responsibility with a custom order
     */
    public static DroneDispatchPriorityHandler createPriorityChainFromStrings(List<String> configPriorityOrder) {
        List<DroneDispatchPriorityHandlerType> priorityOrder = configPriorityOrder.stream()
                .map(DroneDispatchPriorityHandlerType::valueOf)
                .collect(Collectors.toList());
        return createPriorityChain(priorityOrder);
    }

    // List<String> configPriorityOrder = Arrays.asList("DELIVER_FRAGILE_PARCEL","DELIVER_HEAVY_PARCEL",
    // "LOCATION_AT_SOUTH","DEFAULT_PRIORITY");

    //    List<DroneDispatchPriorityHandlerType> priorityOrder = configPriorityOrder.stream()
    //            .map(DroneDispatchPriorityHandlerType::valueOf)
    //            .collect(Collectors.toList());
    /**
     * Create a responsibility chain based on the processor type enumeration list.
     *
     * @param priorityOrder The order list of processor type enumeration
     * @return The starting processor instance of the custom responsibility chain
     */
    public static DroneDispatchPriorityHandler createPriorityChain(List<DroneDispatchPriorityHandlerType> priorityOrder) {

        DroneDispatchPriorityHandler  lastHandler = null;
        DroneDispatchPriorityHandler currentHandler = null;
        DroneDispatchPriorityHandlerType priorityHandlerType;

        for (int priorityCounter = priorityOrder.size() - 1; priorityCounter >= 0; priorityCounter--) {
            priorityHandlerType = priorityOrder.get(priorityCounter);
            currentHandler = priorityHandlerType.createHandler();
            currentHandler.setPriority(priorityCounter);
            currentHandler.setNextHandler(lastHandler);
            lastHandler = currentHandler;
        }
        return currentHandler;
    }




// The old handler construction method has been replaced by
// the more elegant enumeration construction method
//    public static DroneDispatchPriorityHandler creatDroneDispatchPriorityHandler(DroneDispatchPriorityHandlerType type) {
//
//        DroneDispatchPriorityHandler droneDispatchPriorityHandler;
//        switch (type) {
//            case DELIVER_FRAGILE_PARCEL:
//                droneDispatchPriorityHandler =
//                        new DeliverFragileParcelPriorityHandler();
//                break;
//            case DELIVER_HEAVY_PARCEL:
//                droneDispatchPriorityHandler =
//                        new DeliverHeavyParcelPriorityHandler();
//                break;
//            case LOCATION_AT_SOUTH:
//                droneDispatchPriorityHandler =
//                        new LocationSouthPriorityHandler();
//                break;
//            case DEFAULT_PRIORITY:
//                droneDispatchPriorityHandler =
//                        new DefaultPriorityHandler();
//                break;
//            default:
//                droneDispatchPriorityHandler =
//                        new DefaultPriorityHandler();
//                break;
//        }
//        return droneDispatchPriorityHandler;
//    }
}
