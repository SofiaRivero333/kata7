package software.ulpgc.katas.architecture;

public class UnknownCommandException extends RuntimeException {
    public UnknownCommandException(String name) {
        super(name);
    }
}