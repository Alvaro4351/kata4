package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.application.domain.Driver;

public record DriverRequest(int number, String name, String team) {
    public Driver toDriver(){
        return new Driver(number, name, team);
    }
}
