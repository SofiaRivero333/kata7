package software.ulpgc.katas;

import software.ulpgc.katas.architecture.CommandExecutor;
import software.ulpgc.katas.architecture.CommandRegistry;
import software.ulpgc.katas.architecture.commands.FactorialCommand;
import software.ulpgc.katas.architecture.commands.FibonacciCommand;
import software.ulpgc.katas.architecture.commands.MediaCommand;

import software.ulpgc.katas.infrastructure.ConsoleAdapter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CommandRegistry registry = new CommandRegistry();
        registry.register("factorial", new FactorialCommand());
        registry.register("fibonacci", new FibonacciCommand());
        registry.register("media", new MediaCommand());

        ConsoleAdapter console = new ConsoleAdapter(new CommandExecutor(registry));
        String line = args.length == 0 ? readLine() : String.join(" ", args);
        int code = console.run(line, System.out, System.err);

        if (code != 0)
            System.exit(code);
    }

    private static String readLine() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Escribe una operación y sus parámetros:");
            return scanner.hasNextLine() ? scanner.nextLine() : "";
        }
    }
}