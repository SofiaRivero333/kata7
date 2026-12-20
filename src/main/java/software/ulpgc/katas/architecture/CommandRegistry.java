package software.ulpgc.katas.architecture;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CommandRegistry {
    private final Map<String, Command> commands = new HashMap<>();

    public void register(String name, Command command) {
        Objects.requireNonNull(name);
        Objects.requireNonNull(command);

        if (name.isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacío.");

        if (commands.putIfAbsent(name, command) != null)
            throw new IllegalArgumentException("Operación ya registrada: " + name);
    }

    public Command find(String name) {
        Command command = commands.get(name);
        if (command == null)
            throw new UnknownCommandException(name);

        return command;
    }
}