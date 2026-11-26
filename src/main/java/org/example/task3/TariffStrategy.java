package org.example.task3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public interface TariffStrategy {
    double calculateCost(FlightInfo flight);

    String getSchemeName();

    default void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [%s] %s%n", time, this.getClass().getSimpleName(), message);
    }
}