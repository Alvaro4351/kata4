package software.ulpgc.katas.infrastructure.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.http.HttpStatus;
import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.usecases.UseCase;
import software.ulpgc.katas.infrastructure.dto.DriverRequest;

public class RegisterDriverEndPoint implements Handler {

    private final UseCase<Driver, Driver> registerDriver;

    public RegisterDriverEndPoint(UseCase<Driver, Driver> registerDriver) {
        this.registerDriver = registerDriver;
    }

    @Override
    public void handle(Context context) throws Exception {
        Driver driver = registerDriver.execute(driverFrom(context));
        context.status(HttpStatus.CREATED).json(driver);
    }

    private Driver driverFrom(Context context) {
        return context.bodyAsClass(DriverRequest.class).toDriver();
    }
}
