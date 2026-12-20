package software.ulpgc.katas.architecture.commands;

import software.ulpgc.katas.architecture.Arguments;
import software.ulpgc.katas.architecture.Command;

import java.util.Arrays;

public class FibonacciCommand implements Command {
    @Override
    public String execute(Arguments arguments) {
        arguments.requireCount(1);
        int n = arguments.integer(0, 0, 47);

        int[] values = new int[n];
        long a = 0;
        long b = 1;

        for (int i = 0; i < n; i++) {
            values[i] = (int) a;
            long next = a + b;
            a = b;
            b = next;
        }
        return Arrays.toString(values);
    }
}