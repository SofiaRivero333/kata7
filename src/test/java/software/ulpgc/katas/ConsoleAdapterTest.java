package software.ulpgc.katas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.CommandExecutor;
import software.ulpgc.katas.architecture.CommandRegistry;
import software.ulpgc.katas.architecture.commands.FactorialCommand;
import software.ulpgc.katas.architecture.commands.FibonacciCommand;
import software.ulpgc.katas.infrastructure.ConsoleAdapter;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleAdapterTest {
    private CommandRegistry registry;
    private ConsoleAdapter console;

    @BeforeEach
    void setUp() {
        registry = new CommandRegistry();
        registry.register("factorial", new FactorialCommand());
        registry.register("fibonacci", new FibonacciCommand());
        console = new ConsoleAdapter(new CommandExecutor(registry));
    }

    private record Result(int code, String output, String error) {}

    private Result run(String input) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ByteArrayOutputStream err = new ByteArrayOutputStream();

        int code = console.run(input,
                new PrintStream(out, true, StandardCharsets.UTF_8),
                new PrintStream(err, true, StandardCharsets.UTF_8));

        return new Result(code,
                out.toString(StandardCharsets.UTF_8).strip(),
                err.toString(StandardCharsets.UTF_8).strip());
    }

    @Test
    void executesRegisteredCommand() {
        Result result = run("  factorial   5  ");

        assertEquals(0, result.code());
        assertEquals("Resultado: 120", result.output());
        assertEquals("", result.error());
    }

    @Test
    void reportsUnknownCommand() {
        Result result = run("desconocido 5");

        assertEquals(2, result.code());
        assertEquals("", result.output());
        assertEquals("Operación desconocida: desconocido", result.error());
    }

    @Test
    void reportsInvalidNumber() {
        Result result = run("factorial abc");

        assertEquals(2, result.code());
        assertEquals("", result.output());
        assertEquals("Entrada inválida: El parámetro 1 debe ser un entero.",
                result.error());
    }

    @Test
    void reportsValueOutsideRange() {
        Result result = run("factorial 21");

        assertEquals(2, result.code());
        assertEquals("", result.output());
        assertEquals("Entrada inválida: El parámetro 1 debe estar entre 0 y 20.",
                result.error());
    }

    @Test
    void reportsInvalidNumberOfParameters() {
        assertEquals(2, run("").code());
        assertEquals(2, run("factorial").code());
        assertEquals(2, run("factorial 1 2").code());
    }

    @Test
    void registersNewOperationWithoutChangingExecutor() {
        registry.register("doble", arguments -> {
            arguments.requireCount(1);
            return String.valueOf(2L * arguments.integer(0, -1000000, 1000000));
        });

        assertEquals("Resultado: 14", run("doble 7").output());
        assertEquals("Resultado: 120", run("factorial 5").output());
        assertEquals("Resultado: [0, 1, 1]", run("fibonacci 3").output());
    }

    @Test
    void reportsInternalError() {
        registry.register("fallo", arguments -> {
            throw new IllegalStateException("Fallo de prueba");
        });

        Result result = run("fallo");

        assertEquals(1, result.code());
        assertEquals("", result.output());
        assertEquals("Error interno: no se pudo ejecutar la operación.",
                result.error());
    }
}