package software.ulpgc.katas.application.domain;

import software.ulpgc.katas.domain.model.InvalidDataException;

public record Driver(int number, String name, String team) {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 99;

    public Driver {
        require(isInRange(number), "number must be between 1 and 99" );
        require(isPresent(name), "name is required");
        require(isPresent(team), "team is required");
    }

    private static boolean isInRange(int number){
        return number >= MIN_NUMBER && number <= MAX_NUMBER;
    }

    private static boolean isPresent(String text){
        return text != null && !text.isBlank();
    }

    private static void require(boolean condition, String message) {
        if (! condition) throw  new InvalidDataException(message);
    }


}