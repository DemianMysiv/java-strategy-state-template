package org.example.task3;

import java.util.Locale;

public class NightTariff implements TariffStrategy {
    private final double baseRatePerTon;
    private final double nightMultiplier;
    private final double lightingFee;

    public NightTariff(double baseRatePerTon, double nightMultiplier, double lightingFee) {
        this.baseRatePerTon = baseRatePerTon;
        this.nightMultiplier = nightMultiplier;
        this.lightingFee = lightingFee;
    }

    @Override
    public double calculateCost(FlightInfo flight) {
        double cost = flight.getAircraftWeightTons() * baseRatePerTon * nightMultiplier + lightingFee;
        log(String.format(Locale.US,
                "Виконується алгоритм '%s': (%.1f т * $%.2f * %.2f) + $%.2f (освітлення) = $%.2f",
                getSchemeName(), flight.getAircraftWeightTons(), baseRatePerTon, nightMultiplier, lightingFee, cost));
        return cost;
    }

    @Override
    public String getSchemeName() {
        return "Нічний тариф";
    }
}