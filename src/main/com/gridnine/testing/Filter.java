package main.com.gridnine.testing;

import java.util.ArrayList;
import java.util.List;


public class Filter {
    public final List<Rule> rules = new ArrayList<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public List<Flight> filter(List<Flight> flights) {
        return flights.stream()
                .filter(flight -> rules.stream().allMatch(rule -> rule.checkFlight(flight)))
                .toList();
    }

    // Параллельная обработка полетов, если их очень много.//
    public List<Flight> filterParallel(List<Flight> flights) {
        return flights.parallelStream()
                .filter(flight -> rules.stream().allMatch(rule -> rule.checkFlight(flight)))
                .toList();
    }

}
