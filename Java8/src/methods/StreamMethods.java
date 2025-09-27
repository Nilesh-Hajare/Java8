package methods;

import model.Airline;

import java.util.Arrays;
import java.util.List;

public class StreamMethods {
    public static void main(String[] args) {

        List<Airline> airlines = Arrays.asList(
                new Airline("AI", "AIC", "Air India", "India", "DEL"),
                new Airline("BA", "BAW", "British Airways", "United Kingdom", "LHR"),
                new Airline("UA", "UAL", "United Airlines", "United States", "ORD"),
                new Airline("SQ", "SIA", "Singapore Airlines", "Singapore", "SIN"),
                new Airline("EK", "UAE", "Emirates", "United Arab Emirates", "DXB"),
                new Airline("QF", "QFA", "Qantas Airways", "Australia", "SYD")
        );
        Airline unitedStates = airlines.stream()
                .filter(f -> f.getCountrys().equalsIgnoreCase("United States"))
                .findAny().orElse(null);
        System.out.println("Airline from United States: " + unitedStates);

        boolean india = airlines.stream().anyMatch(a -> a.getCountrys().equalsIgnoreCase("India"));
        System.out.println("Is there any airline from India? " + india);

        boolean syd = airlines.stream().allMatch(a -> a.getHub().contains("SYD"));
        System.out.println("Do all airlines have SYD as their hub? " + syd);

        boolean lax = airlines.stream().noneMatch(a -> a.getHub().contains("LAX"));
        System.out.println("Is there no airline with LAX as their hub? " + lax);

    }
}
