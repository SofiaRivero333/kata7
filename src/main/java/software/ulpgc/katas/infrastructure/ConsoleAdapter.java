package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.architecture.Arguments;
import software.ulpgc.katas.architecture.CommandExecutor;
import software.ulpgc.katas.architecture.UnknownCommandException;

import java.io.PrintStream;
import java.util.Arrays;

public class ConsoleAdapter {
    private final CommandExecutor executor;

    public ConsoleAdapter(CommandExecutor executor) {
        this.executor = executor;
    }

    public int run(String line, PrintStream out, PrintStream err) {
        try {
            if (line == null || line.isBlank())
                throw new IllegalArgumentException(
                        "Indica una operación y sus parámetros.");

            String[] parts = line.trim().split("\s+");
            String name = parts[0];
            Arguments arguments = new Arguments(
                    Arrays.asList(parts).subList(1, parts.length));

            out.println("Resultado: " + executor.execute(name, arguments));
            return 0;

        } catch (UnknownCommandException e) {
            err.println("Operación desconocida: " + e.getMessage());
            return 2;
        } catch (IllegalArgumentException e) {
            err.println("Entrada inválida: " + e.getMessage());
            return 2;
        } catch (RuntimeException e) {
            err.println("Error interno: no se pudo ejecutar la operación.");
            return 1;
        }
    }
}