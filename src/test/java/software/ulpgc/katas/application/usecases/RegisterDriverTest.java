package software.ulpgc.katas.application.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.domain.InvalidDataException;
import software.ulpgc.katas.application.ports.DriverRepository;
import software.ulpgc.katas.infrastructure.InMemoryDriverRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RegisterDriverTest {
    private static final Driver LECLERC = new Driver(16, "Charles Leclerc", "Ferrari");
    private static final Driver SAME_NUMBER = new Driver(16, "Other Driver", "Other Team");

    private final DriverRepository repository = new InMemoryDriverRepository();
    private final RegisterDriver registerDriver = new RegisterDriver(repository);

    @Test
    void stores_a_new_driver(){
        registerDriver.execute(LECLERC);
        assertEquals(Optional.of(LECLERC), repository.findBy(16));
    }

    @Test
    void rejects_a_number_already_taken() {
        registerDriver.execute(LECLERC);

        assertThrows(InvalidDataException.class, () -> registerDriver.execute(SAME_NUMBER));
        assertEquals(Optional.of(LECLERC), repository.findBy(16));
    }
}
