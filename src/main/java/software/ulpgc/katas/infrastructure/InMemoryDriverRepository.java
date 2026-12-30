package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.ports.DriverRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDriverRepository implements DriverRepository {

    private final Map<Integer, Driver> drivers = new ConcurrentHashMap<>();

    @Override
    public Optional<Driver> findBy(int number) {
        return Optional.ofNullable(drivers.get(number));
    }

    @Override
    public boolean add(Driver driver) {
        return drivers.putIfAbsent(driver.number(), driver) == null;
    }
}
