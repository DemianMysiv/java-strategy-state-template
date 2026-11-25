package org.example.task1;

public interface FlightState {
    default void openRegistration(Flight flight) { flight.log("Відмова: неможливо відкрити реєстрацію у поточному стані."); }
    default void registerPassenger(Flight flight) { flight.log("Відмова: реєстрація пасажирів зараз недоступна."); }
    default void board(Flight flight) { flight.log("Відмова: неможливо розпочати посадку."); }
    default void depart(Flight flight) { flight.log("Відмова: неможливо здійснити виліт."); }
    default void land(Flight flight) { flight.log("Відмова: неможливо здійснити посадку."); }
    default void delay(Flight flight) { flight.log("Відмова: неможливо затримати рейс."); }
    default void resume(Flight flight) { flight.log("Відмова: рейс не був затриманий, відновлення неможливе."); }
    default void cancel(Flight flight) { flight.log("Відмова: неможливо скасувати рейс у поточному стані."); }
}