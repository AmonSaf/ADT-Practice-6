public class TravelBookingContext {

    private ICostCalculationStrategy strategy;

    public void setStrategy(ICostCalculationStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегия (спооб) не может быть NULL");
        }
        this.strategy = strategy;
    }

    public double calculate(TravelRequest request) {
        if (strategy == null) {
            throw new IllegalStateException("Стратегия (спооб) не выбран");
        }
        return strategy.calculateCost(request);
    }
}