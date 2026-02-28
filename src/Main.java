public class Main {

    public static void main(String[] args) {

        TravelRequest запрос = new TravelRequest(
                1000,
                "business",
                2,
                true,
                true
        );

        TravelBookingContext контекст = new TravelBookingContext();

        контекст.setStrategy(new AirplaneStrategy());
        System.out.println("Стоимость перелёта: " + контекст.calculate(запрос));

        контекст.setStrategy(new TrainStrategy());
        System.out.println("Стоимость поездки на поезде: " + контекст.calculate(запрос));

        контекст.setStrategy(new BusStrategy());
        System.out.println("Стоимость поездки на автобусе: " + контекст.calculate(запрос));
    }
}