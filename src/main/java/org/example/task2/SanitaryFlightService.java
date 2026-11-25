package org.example.task2;

public class SanitaryFlightService extends FlightService {

    public SanitaryFlightService(String flightNumber) {
        super(flightNumber);
    }

    @Override
    protected void unload() {
        log("Етап 2 [Вивантаження]: Евакуація пацієнтів до карет швидкої допомоги.");
    }

    @Override
    protected void cleanCabin() {
        log("Додатковий етап [Прибирання]: Проведено повну медичну дезінфекцію салону.");
    }

    @Override
    protected void load() {
        log("Етап 4 [Завантаження]: Завантаження медичного обладнання, нош та медикаментів.");
    }
}