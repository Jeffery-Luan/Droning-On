package drone.commandbatch;

import drone.Drone;
import drone.Location;

/**
 * DroneLocationAccessRequest

 * Represents a specific drone location access request task,
 * Implements the PriorityRequest interface and supports executing requests by priority.
 */
public class DroneLocationAccessRequest implements PriorityRequest {

    // Context of drone location request, including location and drone information
    private LocationDroneRequestContext context;
    // Service instance for handling location access
    private LocationDroneService service;

    // Request priority, the smaller the number, the higher the priority
    private int  requestPriority;
    // Default highest priority constant
    public static final int MAX_PRIORITY = 0;


    // constructor - Specify the request context, service instance, and priority.
    public DroneLocationAccessRequest(LocationDroneRequestContext context,
                                      LocationDroneService service,int requestPriority){
        this.context =  context;
        this.service =service;
        this.requestPriority = requestPriority;
    }

    // constructor - Specify the request context and use the default service.
    public DroneLocationAccessRequest(LocationDroneRequestContext context,
                                      int requestPriority){
        this.context =  context;
        this.service = new DefaultLocationDroneService();;
        this.requestPriority = requestPriority;
    }

    // constructor - create a request with the drone through the specific location, and use the default service.
    public DroneLocationAccessRequest(Location location,
                                      Drone drone, int requestPriority){
        this.context =  new DefaultLocationDroneRequestContext(location, drone);
        this.service = new DefaultLocationDroneService();
        this.requestPriority = requestPriority;
    }


    // Constructor -  specify the request context and service, and use the default highest priority.
    public DroneLocationAccessRequest(LocationDroneRequestContext context,LocationDroneService service){
        this.context =  context;
        this.service =service;
        this.requestPriority = MAX_PRIORITY;
    }


    /**
     * Execute a specific drone location access request.
     */
    @Override
    public void execute() {
        service.grantDroneAccessLocation(context);
    }

    /**
     * getters & setters
     */
    @Override
    public int getRequestPriority() {
        return requestPriority;
    }

    public LocationDroneRequestContext getContext() {
        return context;
    }

    public void setContext(LocationDroneRequestContext context) {
        this.context = context;
    }

    public LocationDroneService getService() {
        return service;
    }

    public void setService(LocationDroneService service) {
        this.service = service;
    }

    public void setRequestPriority(int requestPriority) {
        this.requestPriority = requestPriority;
    }
}
