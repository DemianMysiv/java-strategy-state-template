package org.example.task1;

public final class DemoTask1 {
    private DemoTask1() {
    }

    public static void run() {
        System.out.println("--- Сценарій 1: Повний цикл рейсу ---");
        Flight flight1 = new Flight("PS-101");
        flight1.openRegistration();
        flight1.registerPassenger();
        flight1.board();
        flight1.depart();
        flight1.land();

        System.out.println("\n--- Сценарій 2: Реєстрація після вильоту ---");
        Flight flight2 = new Flight("BKV-777");
        flight2.openRegistration();
        flight2.board();
        flight2.depart();

        flight2.registerPassenger();



        System.out.println("\n--- Сценарій 3: Затримка під час реєстрації ---");
        Flight flight3 = new Flight("KV-555");
        flight3.openRegistration();
        flight3.registerPassenger();
        flight3.delay();


        flight3.registerPassenger();

        flight3.resume();
        flight3.registerPassenger();
        flight3.board();
    }
}