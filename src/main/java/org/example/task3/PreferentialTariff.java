package org.example.task3;

import java.util.Locale;

public class PreferentialTariff implements TariffStrategy {
    private final double baseRatePerTon;
    private final double discountPercent;

    public PreferentialTariff(double baseRatePerTon, double discountPercent) {
        this.baseRatePerTon = baseRatePerTon;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateCost(FlightInfo flight) {
        double baseCost = flight.getAircraftWeightTons() * baseRatePerTon;
        double cost = baseCost * (1.0 - discountPercent / 100.0);
        log(String.format(Locale.US,
                "Виконується алгоритм '%s': %.1f т * $%.2f з урахуванням знижки %.1f%% = $%.2f",
                getSchemeName(), flight.getAircraftWeightTons(), baseRatePerTon, discountPercent, cost));
        return cost;
    }

    @Override
    public String getSchemeName() {
        return "Пільговий тариф (нові маршрути)";
    }
}