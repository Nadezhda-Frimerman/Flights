package main.com.gridnine.testing;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RuleDepartureNowAndLater ruleDepartureNowAndLater = new RuleDepartureNowAndLater();
        RuleDepartureBeforeArrival ruleDepartureBeforeArrival = new RuleDepartureBeforeArrival();
        RuleMaxGroundTimeTwoHours ruleMaxGroundTimeTwoHours = new RuleMaxGroundTimeTwoHours();

        Filter filterDepartureNowAndLater = new Filter();
        filterDepartureNowAndLater.addRule(ruleDepartureNowAndLater);

        Filter filterDepartureBeforeArrival = new Filter();
        filterDepartureBeforeArrival.addRule(ruleDepartureBeforeArrival);

        Filter filterMaxGroundTimeTwoHours = new Filter();
        filterMaxGroundTimeTwoHours.addRule(ruleMaxGroundTimeTwoHours);

        Filter filterAllRules = new Filter();
        filterAllRules.addRule(ruleDepartureNowAndLater);
        filterAllRules.addRule(ruleDepartureBeforeArrival);
        filterAllRules.addRule(ruleMaxGroundTimeTwoHours);

        List<Flight> flights = FlightBuilder.createFlights();
        toStringFlights(flights);

        List<Flight> flightsDepartureNowAndLater = filterDepartureNowAndLater.filter(flights);
        toStringFlights(flightsDepartureNowAndLater);

        List<Flight> flightsDepartureBeforeArrival = filterDepartureBeforeArrival.filter(flights);
        toStringFlights(flightsDepartureBeforeArrival);

        List<Flight> flightsMaxGroundTimeTwoHours = filterMaxGroundTimeTwoHours.filter(flights);
        toStringFlights(flightsMaxGroundTimeTwoHours);

        List<Flight> flightsAllRules = filterAllRules.filter(flights);
        toStringFlights(flightsAllRules);
    }

    static void toStringFlights(List<Flight> flights) {
        flights.forEach(flight -> {
            System.out.println(flight.toString());
        });
        System.out.println("Итого рейсов: " + flights.size());
    }
}