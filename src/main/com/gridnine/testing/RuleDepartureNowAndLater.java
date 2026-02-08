package main.com.gridnine.testing;

import java.time.LocalDateTime;

public class RuleDepartureNowAndLater implements Rule{
    @Override
    public boolean checkFlight (Flight flight){
        for (int i = 0; i < flight.getSegments().size() - 1; i++) {
            LocalDateTime departureDate = flight.getSegments().get(i).getDepartureDate();
            if (departureDate.isBefore(LocalDateTime.now()))
                return false;
        }
        return true;
    }
}
