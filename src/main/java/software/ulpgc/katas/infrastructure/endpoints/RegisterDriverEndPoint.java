package software.ulpgc.katas.infrastructure.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import org.jetbrains.annotations.NotNull;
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
        registerDriver.execute(driverFrom(context));
    }

    private Driver driverFrom(Context context) {
        return context.bodyAsClass(DriverRequest.class).toDriver();
    }
}
