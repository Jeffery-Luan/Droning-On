package drone;

import drone.deliverstrategy.DroneDeliverGeneralParcelStrategy;
import drone.deliverstrategy.MetaParcelDataDecoratorStrategy;

public class Drone implements Simulation.Tickable {

    enum State {
        WaitingForDispatch,TransitToSuburb, TransitToDelivery, Delivering, TransitToExit, TransitToCentre, Recharge}

    static int count = 1;

    final String id;

    final DispatchCentre dispatchCentre;

    final Suburb suburb;

    Location location;

    Parcel parcel = null;

    State state = State.WaitingForDispatch;

    int transDuration; // Elapsed time before next transition occurs

    //============================================================
    // MY CODE
    // Packaging strategy category, determining the behavior of drone delivery
    // (including movement), as well as the context information of a single journey
    private MetaParcelDataDecoratorStrategy metaParcelDataDecoratorStrategy;
    // MY FUNCTION
    /**
     * Obtain the strategy for convenient use by other modules and
     * journey context information
     * @return MetaParcelDataDecoratorStrategy
     */
    public MetaParcelDataDecoratorStrategy getMetaParcelDataDecoratorStrategy() {
        return metaParcelDataDecoratorStrategy;
    }
    /**
     * Set the delivery strategy for this delivery for the unmanned aerial vehicle
     * @param metaParcelDataDecoratorStrategy  decorator delivery strategy
     *                                         for this delivery
     */
    public void setMetaParcelDataDecoratorStrategy(MetaParcelDataDecoratorStrategy metaParcelDataDecoratorStrategy) {
        this.metaParcelDataDecoratorStrategy = metaParcelDataDecoratorStrategy;
    }
    /**
     * Whether the drone will move at the current tick
     * @return boolean True can move, but Flase cannot
     */
    // I know there is an inverst warning in this place,
    // but ! + canMove is more semantic
    public boolean canMove(){
        return metaParcelDataDecoratorStrategy.canMove(Simulation.now(), this);
    }
    /**
     * Determine whether the drone still has any packages
     * @return Parcel  and null for no Parcel
     */
    public Parcel getParcel() {
        return parcel;
    }
    // END
    //============================================================

    Drone(DispatchCentre dispatchCentre, Suburb suburb) {
        this.dispatchCentre = dispatchCentre;
        this.suburb = suburb;
        this.id = "D" + count++;
        location = null;
        Simulation.register(this);

        // ADD: The default is all ordinary movement behaviors
        this.metaParcelDataDecoratorStrategy =
                new MetaParcelDataDecoratorStrategy(new DroneDeliverGeneralParcelStrategy());
    }

    // CHANGE THE FUNC
    public void tick() {
        Location nextLocation;
        switch (state) {
            case WaitingForDispatch:
                dispatchCentre.requestDispatch(this);
                break;
            case TransitToSuburb:
                // ADD: End this tick behavior if it cannot move
                if (!canMove()) {return;}
                if (transDuration > 0) {
                    transDuration--;
                } else {
                    dispatchCentre.requestAccess(this, suburb.getEntry());
                }
                break;
            case TransitToDelivery:
                // ADD: End this tick behavior if it cannot move
                if (!canMove()) {return;}
                // Counterclockwise: south to parcel street then east to parcel house
                nextLocation = location.getRoad(Suburb.Direction.EAST);
                // East - looking for delivery location - must be a street
                if (nextLocation == null || !((Suburb.StreetId) nextLocation.id).sameStreet(parcel.myStreet())) {
                    // not currently next to parcel address street
                    nextLocation = location.getRoad(Suburb.Direction.SOUTH);
                }
                assert nextLocation != null :
                    "Reached " + location.id + " without finding street:" + parcel.myStreet();
                dispatchCentre.requestAccess(this, nextLocation);
                break;
            case Delivering:

                if (parcel == null) {
                    // ADD: End this tick behavior if it cannot move
                    if (!canMove()) {return;}
                    location.endDelivery();
                    state = State.TransitToExit;
                } else {
                    // ADD: End this tick behavior if it cannot move
                    if (!canMove()) {return;}
                    location.startDelivery();
                    Simulation.deliver(parcel);
                    parcel = null;
                }
                break;
            case TransitToExit:
                // ADD: End this tick behavior if it cannot move
                if (!canMove()) {return;}
                // Counterclockwise: east to Back Ave then north to exit
                nextLocation = location.getRoad(Suburb.Direction.EAST);
                if (nextLocation == null) {
                    nextLocation = location.getRoad(Suburb.Direction.NORTH);
                }
                assert nextLocation != null : "Can't go east or north from " + location.id;
                dispatchCentre.requestAccess(this, nextLocation);
                break;
            case TransitToCentre:
                // ADD: End this tick behavior if it cannot move
                if (!canMove()) {return;}
                if (location != null) location.departDrone();
                if (transDuration > 0) {
                        transDuration--;
                } else {
                        state = State.Recharge;
                }
                break;
            case Recharge:
                state = State.WaitingForDispatch;
                break;
        }
    }

    void dispatch(Parcel parcel) {
        assert state == State.WaitingForDispatch : id + " dispatched when not waiting for dispatch";
        this.parcel = parcel;
        transDuration = dispatchCentre.timeToSuburb;
        state = State.TransitToSuburb;
    }



    public void grantAccess(Location location) {
        switch (state) {
            case TransitToSuburb:
                if (this.location != null) this.location.departDrone();
                location.arriveDrone(this);
                state = State.TransitToDelivery;
                break;
            case TransitToDelivery:
                if (this.location != null) this.location.departDrone();
                location.arriveDrone(this);
                if (location.id.deliveryAddress(parcel.myStreet(), parcel.myHouse())) {
                    state = State.Delivering;
                }
                break;
            case TransitToExit:
                if (this.location != null) this.location.departDrone();
                location.arriveDrone(this);
                if (location == suburb.getExit()) {
                    state = State.TransitToCentre;
                    transDuration = dispatchCentre.timeToSuburb;
                }
                break;
            default:
                assert false : id + " access granted to " + location.id + " in non-requesting state " + state;
        }
    }

    public String toString() { return id; }

    void setLocation(Location location) { this.location = location; }

    public Location getLocation() { return location; }

    public void add(Parcel item) {
        parcel = item;
    }

}
