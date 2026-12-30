package software.ulpgc.katas.application.usecases;

public interface UseCase<I, O> {
    O execute(I input);

}
