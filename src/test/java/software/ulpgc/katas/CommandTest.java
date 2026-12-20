package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.Arguments;
import software.ulpgc.katas.architecture.commands.FactorialCommand;
import software.ulpgc.katas.architecture.commands.FibonacciCommand;
import software.ulpgc.katas.architecture.commands.MediaCommand;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    private Arguments args(String... values) {
        return new Arguments(List.of(values));
    }

    @Test
    void calculatesFactorial() {
        FactorialCommand command = new FactorialCommand();

        assertEquals("1", command.execute(args("0")));
        assertEquals("120", command.execute(args("5")));
        assertEquals("2432902008176640000", command.execute(args("20")));
    }

    @Test
    void rejectsFactorialOutsideRange() {
        FactorialCommand command = new FactorialCommand();

        assertThrows(IllegalArgumentException.class,
                () -> command.execute(args("-1")));
        assertThrows(IllegalArgumentException.class,
                () -> command.execute(args("21")));
    }

    @Test
    void calculatesFibonacci() {
        FibonacciCommand command = new FibonacciCommand();

        assertEquals("[]", command.execute(args("0")));
        assertEquals("[0]", command.execute(args("1")));
        assertEquals("[0, 1, 1, 2, 3, 5, 8, 13]", command.execute(args("8")));

        String result = command.execute(args("47"));
        assertEquals(47, result.split(",").length);
        assertTrue(result.endsWith(", 1836311903]"));
    }

    @Test
    void rejectsFibonacciOutsideRange() {
        FibonacciCommand command = new FibonacciCommand();

        assertThrows(IllegalArgumentException.class,
                () -> command.execute(args("-1")));
        assertThrows(IllegalArgumentException.class,
                () -> command.execute(args("48")));
    }

    @Test
    void calculatesAdditionalOperation() {
        MediaCommand command = new MediaCommand();

        assertEquals("5.0", command.execute(args("4", "6")));
        assertEquals("1.0", command.execute(args("-4", "6")));
        assertEquals("1000000.0", command.execute(args("1000000", "1000000")));
    }

    @Test
    void rejectsInvalidArguments() {
        FactorialCommand factorial = new FactorialCommand();
        MediaCommand additional = new MediaCommand();

        assertThrows(IllegalArgumentException.class,
                () -> factorial.execute(args("abc")));
        assertThrows(IllegalArgumentException.class,
                () -> factorial.execute(args("2147483648")));
        assertThrows(IllegalArgumentException.class,
                () -> factorial.execute(args()));
        assertThrows(IllegalArgumentException.class,
                () -> factorial.execute(args("1", "2")));
        assertThrows(IllegalArgumentException.class,
                () -> additional.execute(args("4")));
        assertThrows(IllegalArgumentException.class,
                () -> additional.execute(args("4", "1000001")));
    }
}