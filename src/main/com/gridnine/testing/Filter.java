package main.com.gridnine.testing;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Filter {
    private final List<Rule> rules = new ArrayList<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public List<Flight> filter(List<Flight> flights) {
        return flights.stream()
                .filter(flight -> rules.stream().allMatch(rule -> rule.checkFlight(flight)))
                .collect(Collectors.toList());
    }

    public List<Flight> filterParallel(List<Flight> flights) {
        return flights.parallelStream()
                .filter(flight -> rules.stream().allMatch(rule -> rule.checkFlight(flight)))
                .collect(Collectors.toList());
    }
}
