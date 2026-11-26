package org.example.task3;

public class Task3Demo {
    public static void run() {
        FlightInfo flight = new FlightInfo("PS-305", "SkyLine Air", 75.0, 160);

        TariffStrategy weightTariff = new WeightBasedTariff(45.00);
        TariffStrategy passengerTariff = new PassengerBasedTariff(18.00);
        TariffStrategy fixedTariff = new FixedContractTariff(2500.00);
        TariffStrategy preferentialTariff = new PreferentialTariff(45.00, 40.0);
        TariffStrategy nightTariff = new NightTariff(45.00, 1.30, 300.00);

        System.out.println("=== СЦЕНАРІЙ 1: Розрахунок вартості одного рейсу за трьома схемами ===");
        BillingService billingService = new BillingService("SkyLine Air", weightTariff);
        billingService.calculateInvoice(flight);

        System.out.println();
        billingService.setTariffStrategy(passengerTariff);
        billingService.calculateInvoice(flight);

        System.out.println();
        billingService.setTariffStrategy(fixedTariff);
        billingService.calculateInvoice(flight);

        System.out.println("\n=== СЦЕНАРІЙ 2: Зміна схеми авіакомпанії з 'За вагою' на 'Пільгова' ===");
        billingService.setTariffStrategy(weightTariff);
        billingService.calculateInvoice(flight);

        System.out.println();
        billingService.setTariffStrategy(preferentialTariff);
        billingService.calculateInvoice(flight);

        System.out.println("\n=== СЦЕНАРІЙ 3: Додавання нової схеми 'Нічний тариф' одним класом ===");
        billingService.setTariffStrategy(nightTariff);
        billingService.calculateInvoice(flight);
    }
}