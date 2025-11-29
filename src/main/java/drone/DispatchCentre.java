package drone;
import drone.commandbatch.PriorityLocationRequestBatchExecutor;
import drone.deliverstrategy.DeliverParcelStrategyFactory;
import drone.deliverstrategy.MetaParcelDataDecoratorStrategy;
import drone.priorityhandler.DroneDispatchPriorityHandler;
import drone.priorityhandler.DroneDispatchPriorityHandlerFactory;

import java.util.*;

public class DispatchCentre implements Simulation.Tickable {

    final int numdrones;

    public final int timeToSuburb;

    public final int weightThreshold;

    final Queue<Parcel> waitingForDelivery;

    final Set<Drone> drones;

    final Map<Location,List<Drone>> requests = new LinkedHashMap<>();

    public boolean someItems() {
        return !waitingForDelivery.isEmpty();
    }

    //============================================================
    // MY CODE
    // The location request batch processor is also responsible for registering requests
    private final PriorityLocationRequestBatchExecutor requestBatchExecutor;
    // The responsibility chain head is used to provide priority,
    // allowing batch processors to handle request conflicts according to priority
    private final DroneDispatchPriorityHandler priorityHandlerChain;
    // END
    //============================================================

    DispatchCentre(Suburb suburb, int timeToSuburb, int numdrones, int weightThreshold) {
        this.timeToSuburb = timeToSuburb; // Distance away suburb is from dispatch centre
        this.weightThreshold = weightThreshold;
        this.numdrones = numdrones;
        waitingForDelivery = new LinkedList<>();
        drones = new HashSet<>();
        for (int i = 0; i < numdrones; i++) drones.add(new Drone(this, suburb));
        Simulation.register(this);

        // Add "backwards paths" ordering of locations to request map
        for (Location l = suburb.backAvenue; l != null; l = l.getRoad(Suburb.Direction.SOUTH)) {
            requests.put(l, new ArrayList<>());
        }
        for (int i = 0; i < suburb.NUMSTREETS; i++) {
            Location e = suburb.streets[i];
            for (int j = 0; j < suburb.NUMHOUSES; j++) e = e.getRoad(Suburb.Direction.EAST);
            for (int j = 0; j < suburb.NUMHOUSES; j++) {
                e = e.getRoad(Suburb.Direction.WEST);
                requests.put(e, new ArrayList<>());
            }
        }
        Location e = suburb.outAvenue;
        while (e.getRoad(Suburb.Direction.SOUTH) != null) e = e.getRoad(Suburb.Direction.SOUTH);
        for (Location l = e; l != null; l = l.getRoad(Suburb.Direction.NORTH)) {
            requests.put(l, new ArrayList<>());
        }
        // System.out.println(requests.keySet());

        // ADD:
        // new requests batch processor
        requestBatchExecutor = new PriorityLocationRequestBatchExecutor();
        // new responsibility chain head
        priorityHandlerChain = DroneDispatchPriorityHandlerFactory.createPriorityChain();

        // Just for demonstration, how will the task description define the
        // chain of responsibility in the future configuration file
        // Custom priority order (selectable for future expansion)
        // List<String> customOrder = Arrays.asList("DELIVER_FRAGILE_PARCEL","DELIVER_HEAVY_PARCEL",
        // "LOCATION_AT_SOUTH","DEFAULT_PRIORITY");
        // createPriorityChainFromStrings(customOrder)

    }

    void arrive(List<Parcel> parcels) {
        for (Parcel parcel : parcels) {
            waitingForDelivery.add(parcel);
            String s = "Arrived: " + parcel;
            System.out.println(s);
            Simulation.logger.logEvent("%5d: %s\n", Simulation.now(), s);        }
    }

    boolean isHeavy(Parcel parcel) {
        return parcel.myWeight() > weightThreshold;
    }

    public void requestDispatch(Drone drone) {
        if (!waitingForDelivery.isEmpty()) {

            Parcel waitingParcel = waitingForDelivery.remove();


            // ADD:
            // Automatically select the corresponding strategy based on the
            // waiting Parcel, and attach the package metadata to the strategy
            MetaParcelDataDecoratorStrategy
                    strategy = DeliverParcelStrategyFactory.
                    creatMetaParcelDataDecoratorStrategy(waitingParcel, isHeavy(waitingParcel));
            // Set the delivery mode and delivery context information of the unmanned aerial vehicle
            drone.setMetaParcelDataDecoratorStrategy(strategy);
            drone.dispatch(waitingParcel);
            drones.remove(drone);
        } else {
            drones.add(drone);  // Track waiting drones
        }
    }

    public boolean allDronesBack() { return drones.size() == numdrones; }

//  Simple access accepting any request for a free location
    void requestAccess(Drone drone, Location location) {
        // OLD COD
        // if (location.drone == null) drone.grantAccess(location); // First in
        // first served

        // ADD: Store the request commands at different locations for convenient
        // batch processing in the future
        // Record location request
        requests.computeIfAbsent(location, k -> new ArrayList<>()).add(drone);
        // Register the request command to the batch processing system
        requestBatchExecutor.registerLocationRequestCommand(drone, location,
                priorityHandlerChain.canHandle(location,drone));
    }

    public void tick() {
        // Ticked after all drones

        // ADD: batch Execute the cached request
        requestBatchExecutor.requestBatchSpecifyOrderExecute(this.requests);
        requestBatchExecutor.clearRequests(); // Clear the cache of the current moment
    }
}
