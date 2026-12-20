package software.ulpgc.katas.architecture;

public class CommandExecutor {
    private final CommandRegistry registry;

    public CommandExecutor(CommandRegistry registry) {
        this.registry = registry;
    }

    public String execute(String name, Arguments arguments) {
        return registry.find(name).execute(arguments);
    }
}