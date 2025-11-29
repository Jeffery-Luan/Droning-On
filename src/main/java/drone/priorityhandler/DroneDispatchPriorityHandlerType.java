package drone.priorityhandler;

/**
 * DroneDispatchPriorityHandlerType

 * The enumeration defines the types of various drone dispatch priority handlers.
 * Each type is bound to a class reference of a specific handler for dynamic instantiation.
 */
public enum DroneDispatchPriorityHandlerType {
    DELIVER_FRAGILE_PARCEL(DeliverFragileParcelPriorityHandler.class),
    DELIVER_HEAVY_PARCEL(DeliverHeavyParcelPriorityHandler.class),
    LOCATION_AT_SOUTH(LocationSouthPriorityHandler.class),
    DEFAULT_PRIORITY(DefaultPriorityHandler.class);

    // Class reference of the corresponding processor
    private final Class<? extends DroneDispatchPriorityHandler> handlerClass;

    /**
     * Construct an enumeration instance and bind a specific handler class.
     *
     * @param handlerClass handler class reference
     */
    DroneDispatchPriorityHandlerType(Class<? extends DroneDispatchPriorityHandler> handlerClass) {
        this.handlerClass = handlerClass;
    }

    /**
     * Create an instance of a specific processor.
     *
     * @return a processor instance of the corresponding type
     * @throws RuntimeException If the processor instantiation fails, an exception is thrown
     */
    public DroneDispatchPriorityHandler createHandler() {
        try {
            return handlerClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("DroneDispatchPriorityHandler " +
                    "instantiation ERROR: " + handlerClass.getSimpleName(), e);
        }
    }
}
