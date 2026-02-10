package test.com.gridnine.testing;

import main.com.gridnine.testing.Filter;
import main.com.gridnine.testing.Flight;
import main.com.gridnine.testing.FlightBuilder;
import main.com.gridnine.testing.Rule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FilterTest {
    private Filter filter;
    private List<Flight> testFlights;

        @BeforeEach
    void setUp() {
        filter = new Filter();
        testFlights = FlightBuilder.createFlights();
    }
    @Test
    void filterWithNoRulesReturnsAllFlights() {
        List<Flight> result = filter.filter(testFlights);
        assertEquals(6, result.size());

    }
    @Test
    void filterWithAlwaysTrueRuleReturnsAllFlights() {
        filter.addRule(new AlwaysTrueRule());
        List<Flight> result = filter.filter(testFlights);
        assertEquals(6, result.size());
    }
    @Test
    void filter_withOneFailingRule_returnsEmpty() {
        filter.addRule(new AlwaysFalseRule());
        List<Flight> result = filter.filter(testFlights);
        assertTrue(result.isEmpty());
    }
    @Test
    void filter_withTwoRules_bothMustPass() {
        filter.addRule(new AlwaysTrueRule());
        filter.addRule(new AlwaysFalseRule());
        List<Flight> result = filter.filter(testFlights);
        assertTrue(result.isEmpty());
    }
    @Test
    void addRuleMultipleRulesAccumulates() {
        assertEquals(0, filter.rules.size());
        filter.addRule(new AlwaysTrueRule());
        filter.addRule(new AlwaysTrueRule());
        assertEquals(2, filter.rules.size());
    }
    @Test
    void filterEmptyFlightsListReturnsEmpty() {
        List<Flight> emptyFlights = List.of();
        List<Flight> result = filter.filter(emptyFlights);
        assertTrue(result.isEmpty());
    }


    // Правило ВСЕГДА true
    class AlwaysTrueRule implements Rule {
        @Override
        public boolean checkFlight(Flight flight) {
            return true;
        }
    }

    // Правило ВСЕГДА false
    class AlwaysFalseRule implements Rule {
        @Override
        public boolean checkFlight(Flight flight) {
            return false;
        }
    }
}