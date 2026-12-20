package software.ulpgc.katas.architecture;

public interface Command {
    String execute(Arguments arguments);
}