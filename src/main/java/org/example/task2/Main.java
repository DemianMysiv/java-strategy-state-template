package org.example.task2;

public class Main {
    public static void main(String[] args) {
        runTask2();
    }

    public static void runTask2() {
        System.out.println("--- Сценарій 1: Пасажирський рейс ---");
        FlightService passengerFlight = new PassengerFlightService("PS-101");
        passengerFlight.serviceFlight();

        System.out.println("\n--- Сценарій 2: Вантажний рейс ---");
        FlightService cargoFlight = new CargoFlightService("CARGO-404");
        cargoFlight.serviceFlight();

        System.out.println("\n--- Сценарій 3: Новий тип (Санітарний рейс) ---");
        FlightService sanitaryFlight = new SanitaryFlightService("MED-911");
        sanitaryFlight.serviceFlight();
    }
}