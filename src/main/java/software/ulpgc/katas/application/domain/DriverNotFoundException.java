package software.ulpgc.katas.application.domain;

public class DriverNotFoundException extends RuntimeException {
    public DriverNotFoundException(int number) {
        super("there is no driver with number " + number);
    }
}
