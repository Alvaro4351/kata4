package software.ulpgc.katas.infrastructure;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.http.HttpStatus;
import io.javalin.json.JsonMapper;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.katas.application.domain.DriverNotFoundException;
import software.ulpgc.katas.application.domain.InvalidDataException;
import software.ulpgc.katas.infrastructure.dto.ErrorResponse;

public class WebServer {
    private final JsonMapper jsonMapper;
    private final Handler findDriver;
    private final Handler registerDriver;

    public WebServer(JsonMapper jsonMapper, Handler findDriver, Handler registerDriver) {
        this.jsonMapper = jsonMapper;
        this.findDriver = findDriver;
        this.registerDriver = registerDriver;
    }

    public void start(int port){
        Javalin.create(this::configure).start(port);
    }

    private void configure(JavalinConfig config) {
        config.jsonMapper(jsonMapper);
        addRoutes(config);
        addErrors(config);
    }

    private void addRoutes(JavalinConfig config) {
        config.routes.get("/drivers/{number}", findDriver);
        config.routes.post("/drivers", registerDriver);
    }

    private void addErrors(JavalinConfig config){
        config.routes.exception(InvalidDataException.class,
                (error, context) -> respond(context, HttpStatus.BAD_REQUEST, error));
        config.routes.exception(DriverNotFoundException.class,
                (error, context) -> respond(context, HttpStatus.NOT_FOUND, error));
    }

    private void respond(Context context, HttpStatus status, Exception error) {
        context.status(status).json(new ErrorResponse(error.getMessage()));
    }
}
