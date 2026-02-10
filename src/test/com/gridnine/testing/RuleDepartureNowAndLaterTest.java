package test.com.gridnine.testing;

import main.com.gridnine.testing.Flight;
import main.com.gridnine.testing.RuleDepartureNowAndLater;
import main.com.gridnine.testing.Segment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDateTime;

class RuleDepartureNowAndLaterTest {
    private final RuleDepartureNowAndLater ruleDepartureNowAndLater = new RuleDepartureNowAndLater();

    @Test
    void shouldReturnTrueWhenFlightIsCorrect() {

        List<Segment> segments = new ArrayList<>();
        segments.add(new Segment(LocalDateTime.now().plusHours(1), LocalDateTime.now().plusHours(2)));
        segments.add(new Segment(LocalDateTime.now().plusHours(3), LocalDateTime.now().plusHours(5)));

        Flight testFlight = new Flight(segments);

        Assertions.assertTrue(ruleDepartureNowAndLater.checkFlight(testFlight));
    }

    @Test
    void shouldReturnFalseWhenFlightIsNotCorrect() {

        List<Segment> segments = new ArrayList<>();
        segments.add(new Segment(LocalDateTime.now().minusHours(2), LocalDateTime.now().plusHours(2)));
        segments.add(new Segment(LocalDateTime.now().plusHours(3), LocalDateTime.now().plusHours(5)));

        Flight testFlight = new Flight(segments);

        Assertions.assertFalse(ruleDepartureNowAndLater.checkFlight(testFlight));
    }

}