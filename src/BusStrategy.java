public class BusStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {

        double basePrice = request.getDistance() * 0.2;

        if (request.hasDiscount()) {
            basePrice *= 0.8;
        }

        return basePrice * request.getPassengers();
    }
}