package main.com.gridnine.testing;

import java.time.Duration;

public class RuleMaxGroundTimeTwoHours implements Rule{
    @Override
    public boolean checkFlight (Flight flight){
        for (int i = 0; i < flight.getSegments().size() - 1; i++) {
            Segment current = flight.getSegments().get(i);
            Segment next = flight.getSegments().get(i + 1);
            Duration ground = Duration.between(
                    current.getArrivalDate(), next.getDepartureDate());
            if (ground.toHours() > 2) return false;
        }
        return true;
    };
}
