package main.com.gridnine.testing;

import java.time.Duration;

@FunctionalInterface
public interface Rule {
    boolean checkFlight (Flight flight);

}
