package software.ulpgc.katas;

import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.ports.DriverRepository;
import software.ulpgc.katas.application.usecases.FindDriver;
import software.ulpgc.katas.application.usecases.RegisterDriver;
import software.ulpgc.katas.infrastructure.GsonJsonMapper;
import software.ulpgc.katas.infrastructure.InMemoryDriverRepository;
import software.ulpgc.katas.infrastructure.WebServer;
import software.ulpgc.katas.infrastructure.endpoints.FindDriverEndPoint;
import software.ulpgc.katas.infrastructure.endpoints.RegisterDriverEndPoint;

import java.util.List;

public class Main {
    private static final int PORT = 8080;
    private static final List<Driver> SAMPLE_DRIVERS = List.of(
            new Driver(14, "Fernando Alonso", "Aston Martin"),
            new Driver(55, "Carlos Sainz", "Williams")
    );

    public static void main(String[] args) {
        webServer(repositoryWithSamples()).start(PORT);
    }

    private static DriverRepository repositoryWithSamples() {
        DriverRepository repository = new InMemoryDriverRepository();
        SAMPLE_DRIVERS.forEach(repository::add);
        return repository;
    }

    private static WebServer webServer(DriverRepository repository) {
        return new WebServer(
                new GsonJsonMapper(),
                new FindDriverEndPoint(new FindDriver(repository)),
                new RegisterDriverEndPoint(new RegisterDriver(repository))
        );
    }
}