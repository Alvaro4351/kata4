package software.ulpgc.katas.application.ports;

import software.ulpgc.katas.application.domain.Driver;

import java.util.Optional;

public interface DriverRepository {
    Optional<Driver> findBy(int number);
    boolean add(Driver driver);
}
