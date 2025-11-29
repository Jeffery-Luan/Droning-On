package drone.commandbatch;

import drone.Drone;
import drone.Location;

import java.util.*;
import java.util.stream.Collectors;

/**
 * PriorityLocationRequestBatchExecutor

 * This class is used to manage and request drone access locations in batches,
 * sort and execute the priority of the requests.
 */
public class PriorityLocationRequestBatchExecutor {

    // Stores a list of all drone location access requests
    private final List<DroneLocationAccessRequest> LocationRequestList;

    // constructor
    public PriorityLocationRequestBatchExecutor() {
        this.LocationRequestList = new ArrayList<>();
    }

    /**
     * Register a new drone location access request.
     *
     * @param drone used for provide drone info
     * @param location provide the info of the location
     * @param priority smaller the value means higher priority
     */
    public void registerLocationRequestCommand(Drone drone,
                                               Location location, int priority) {
 LocationDroneRequestContext context =
                new DefaultLocationDroneRequestContext(location, drone);

        DroneLocationAccessRequest request = new DroneLocationAccessRequest(context,
                priority);
        LocationRequestList.add(request);
    }

    /**
     * Batch process location access requests in a specified order.
     *
     * @param locationRequest mapping relationship: location and list of drones requesting access to that location
     */
    public void requestBatchSpecifyOrderExecute(Map<Location,List<Drone>> locationRequest){


        for (Map.Entry<Location, List<Drone>> pair : locationRequest.entrySet()) {

            Location location = pair.getKey();

            // Find all requests for this location
            List<DroneLocationAccessRequest> requestLocation = LocationRequestList.stream()
                    .filter(request -> request.getContext().getLocation().equals(location))
                    .collect(Collectors.toList());

            // Check if there is a request for that location, try to process the highest priority request
            if (!requestLocation.isEmpty()) {
                DroneLocationAccessRequest topRequest =
                        requestLocation.get(0);
                // Check if location is available
                if (topRequest.getService().isEmptyLocation(topRequest.getContext())) {
                    // Get the highest priority request and execute it
                    DroneLocationAccessRequest highestPriorityRequest = findHighestPriorityRequest(requestLocation);
                    highestPriorityRequest.execute();
                }
            }
        }
    }

    /**
     * Find the request with the highest priority (the smallest value) in the list.
     *
     * @param list request list
     * @return Returns the request instance with the highest priority, or null if there is no request
     */
    private DroneLocationAccessRequest findHighestPriorityRequest(List<DroneLocationAccessRequest> list) {
        return list.stream()
                .min(Comparator.comparingInt(PriorityRequest::getRequestPriority))
                .orElse(null);
    }

    /**
     * Clear all registered requests.
     */
    public void clearRequests() {
        LocationRequestList.clear();
    }


    // The old method was used to implement Task 2
//    private void tryExecuteFirstRequest(Location location,
//                                           List<DroneDispatchRequest> request) {
//        if (null ==location.drone && !request.isEmpty()) {
//            request.getFirst().execute();
//        }
//    }
//

}
