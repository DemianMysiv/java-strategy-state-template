package org.example.task3;

import java.util.Locale;

public class WeightBasedTariff implements TariffStrategy {
    private final double ratePerTon;

    public WeightBasedTariff(double ratePerTon) {
        this.ratePerTon = ratePerTon;
    }

    @Override
    public double calculateCost(FlightInfo flight) {
        double cost = flight.getAircraftWeightTons() * ratePerTon;
        log(String.format(Locale.US,
                "Виконується алгоритм '%s': %.1f т * $%.2f = $%.2f",
                getSchemeName(), flight.getAircraftWeightTons(), ratePerTon, cost));
        return cost;
    }

    @Override
    public String getSchemeName() {
        return "За вагою літака";
    }
}