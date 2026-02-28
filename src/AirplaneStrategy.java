public class AirplaneStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {

        double basePrice = request.getDistance() * 0.5;

        if (request.getServiceClass().equalsIgnoreCase("business")) {
            basePrice *= 1.8;
        }

        if (request.hasBaggage()) {
            basePrice += 50;
        }

        if (request.hasDiscount()) {
            basePrice *= 0.9;
        }

        return basePrice * request.getPassengers();
    }
}