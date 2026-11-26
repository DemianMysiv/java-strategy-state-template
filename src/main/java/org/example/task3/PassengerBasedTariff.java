package org.example.task3;

import java.util.Locale;

public class PassengerBasedTariff implements TariffStrategy {
    private final double ratePerPassenger;

    public PassengerBasedTariff(double ratePerPassenger) {
        this.ratePerPassenger = ratePerPassenger;
    }

    @Override
    public double calculateCost(FlightInfo flight) {
        double cost = flight.getPassengerCount() * ratePerPassenger;
        log(String.format(Locale.US,
                "Виконується алгоритм '%s': %d пас. * $%.2f = $%.2f",
                getSchemeName(), flight.getPassengerCount(), ratePerPassenger, cost));
        return cost;
    }

    @Override
    public String getSchemeName() {
        return "За кількістю пасажирів";
    }
}