package software.ulpgc.katas.application.usecases;

import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.domain.DriverNotFoundException;
import software.ulpgc.katas.application.ports.DriverRepository;

public class FindDriver implements UseCase<Integer, Driver>{

    private final DriverRepository repository;

    public FindDriver(DriverRepository repository) {
        this.repository = repository;
    }

    @Override
    public Driver execute(Integer number) {
        return repository.findBy(number)
                .orElseThrow(() -> new DriverNotFoundException(number));
    }
}
