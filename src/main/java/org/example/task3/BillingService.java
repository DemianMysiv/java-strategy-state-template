package org.example.task3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class BillingService {
    private final String airlineName;
    private TariffStrategy tariffStrategy;

    public BillingService(String airlineName, TariffStrategy tariffStrategy) {
        this.airlineName = airlineName;
        this.tariffStrategy = tariffStrategy;
        log("Ініціалізовано розрахунковий профіль для '" + airlineName + "'. Активний алгоритм: '" + tariffStrategy.getSchemeName() + "'.");
    }

    public void setTariffStrategy(TariffStrategy newStrategy) {
        String oldScheme = this.tariffStrategy.getSchemeName();
        this.tariffStrategy = newStrategy;
        log("Зміна тарифної схеми для '" + airlineName + "': '" + oldScheme + "' -> '" + newStrategy.getSchemeName() + "'.");
    }

    public double calculateInvoice(FlightInfo flight) {
        log("Виставлення рахунку для рейсу " + flight.getFlightNumber() + " за алгоритмом: '" + tariffStrategy.getSchemeName() + "'.");
        double totalCost = tariffStrategy.calculateCost(flight);
        log(String.format(Locale.US, "Рахунок для рейсу %s сформовано. Сума до сплати: $%.2f", flight.getFlightNumber(), totalCost));
        return totalCost;
    }

    private void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [BillingService] %s%n", time, message);
    }
}