package software.ulpgc.katas.infrastructure;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import io.javalin.json.JsonMapper;
import software.ulpgc.katas.application.domain.InvalidDataException;
import software.ulpgc.katas.infrastructure.dto.DriverRequest;

import java.lang.reflect.Type;
import java.util.Optional;

public class GsonJsonMapper implements JsonMapper {
    private final Gson gson = new Gson();

    @Override
    public String toJsonString(Object object, Type type){
        return gson.toJson(object, type);
    }

    @Override
    public <T> T fromJsonString(String json, Type targetType){
        return required(parse(json, targetType));
    }

    private <T> T parse(String json, Type targetType) {
        try{
            return gson.fromJson(json, targetType);
        } catch (JsonParseException e){
            throw new InvalidDataException("the body does not have the expected JSON format");
        }
    }

    private <T> T required(T value) {
        return Optional.ofNullable(value)
                .orElseThrow(() -> new InvalidDataException("the body is empty"));
    }

}
