package software.ulpgc.katas.application.usecases;

import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.domain.InvalidDataException;
import software.ulpgc.katas.application.ports.DriverRepository;

public class RegisterDriver implements UseCase<Driver, Driver>{
    private final DriverRepository repository;

    public RegisterDriver(DriverRepository repository) {
        this.repository = repository;
    }

    @Override
    public Driver execute(Driver driver) {
        if (!repository.add(driver)) throw takenNumber(driver);
        return driver;

    }

    private InvalidDataException takenNumber(Driver driver) {
        return new InvalidDataException("number " + driver.number() + " is already taken");
    }
}
