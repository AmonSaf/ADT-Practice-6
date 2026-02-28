public class TravelRequest {

    private double distance;
    private String serviceClass; // economy, business
    private int passengers;
    private boolean hasDiscount;
    private boolean hasBaggage;

    public TravelRequest(double distance, String serviceClass,
                         int passengers, boolean hasDiscount,
                         boolean hasBaggage) {

        if (distance <= 0 || passengers <= 0) {
            throw new IllegalArgumentException("Distance and passengers must be positive");
        }

        this.distance = distance;
        this.serviceClass = serviceClass;
        this.passengers = passengers;
        this.hasDiscount = hasDiscount;
        this.hasBaggage = hasBaggage;
    }

    public double getDistance() { return distance; }
    public String getServiceClass() { return serviceClass; }
    public int getPassengers() { return passengers; }
    public boolean hasDiscount() { return hasDiscount; }
    public boolean hasBaggage() { return hasBaggage; }
}