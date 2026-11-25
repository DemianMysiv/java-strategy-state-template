package org.example.task3;

import java.util.Locale;

public class FixedContractTariff implements TariffStrategy {
    private final double fixedAmount;

    public FixedContractTariff(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }

    @Override
    public double calculateCost(FlightInfo flight) {
        log(String.format(Locale.US,
                "Виконується алгоритм '%s': фіксована ставка = $%.2f",
                getSchemeName(), fixedAmount));
        return fixedAmount;
    }

    @Override
    public String getSchemeName() {
        return "Фіксований договірний тариф";
    }
}