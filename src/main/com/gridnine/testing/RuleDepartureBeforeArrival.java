package main.com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;

public class RuleDepartureBeforeArrival implements Rule{
    @Override
    public boolean checkFlight (Flight flight){
        for (int i = 0; i < flight.getSegments().size() - 1; i++) {
            LocalDateTime departureDate = flight.getSegments().get(i).getDepartureDate();
            LocalDateTime arrivalDate = flight.getSegments().get(i).getArrivalDate();
            if (arrivalDate.isBefore(departureDate))
                return false;
        }
        return true;
    }
}
