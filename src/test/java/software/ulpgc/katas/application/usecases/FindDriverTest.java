package software.ulpgc.katas.application.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.domain.DriverNotFoundException;
import software.ulpgc.katas.application.ports.DriverRepository;
import software.ulpgc.katas.infrastructure.InMemoryDriverRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FindDriverTest {
    private static final Driver ALONSO = new Driver(14, "Fernando Alonso", "Aston Martin");

    private final DriverRepository repository = new InMemoryDriverRepository();
    private final FindDriver findDriver = new FindDriver(repository);

    @Test
    void finds_a_driver_by_number() {
        repository.add(ALONSO);

        assertEquals(ALONSO, findDriver.execute(14));
    }

    @Test
    void fails_when_the_driver_does_not_exist() {
        assertThrows(DriverNotFoundException.class, () -> findDriver.execute(14));
    }
}