package software.ulpgc.katas.infrastructure.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.http.HttpStatus;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.katas.application.domain.Driver;
import software.ulpgc.katas.application.domain.InvalidDataException;
import software.ulpgc.katas.application.usecases.UseCase;

public class FindDriverEndpoint implements Handler {
    private final UseCase<Integer, Driver> findDriver;

    public FindDriverEndpoint(UseCase<Integer, Driver> findDriver) {
        this.findDriver = findDriver;
    }

    @Override
    public void handle(Context context) throws Exception {
        Driver driver = findDriver.execute(numberFrom(context));
        context.status(HttpStatus.OK).json(driver);
    }

    private int numberFrom(Context context) {
        try{
            return Integer.parseInt(context.pathParam("number"));
        } catch (NumberFormatException e) {
            throw new InvalidDataException("the driver number must be an integer");
        }
    }
}
