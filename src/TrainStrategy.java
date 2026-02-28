public class TrainStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {

        double basePrice = request.getDistance() * 0.3;

        if (request.getServiceClass().equalsIgnoreCase("business")) {
            basePrice *= 1.5;
        }

        if (request.hasDiscount()) {
            basePrice *= 0.85;
        }

        return basePrice * request.getPassengers();
    }
}