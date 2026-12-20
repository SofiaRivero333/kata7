package software.ulpgc.katas.architecture.commands;

import software.ulpgc.katas.architecture.Arguments;
import software.ulpgc.katas.architecture.Command;

public class FactorialCommand implements Command {
    @Override
    public String execute(Arguments arguments) {
        arguments.requireCount(1);
        int n = arguments.integer(0, 0, 20);

        long result = 1;
        for (int i = 2; i <= n; i++)
            result *= i;

        return String.valueOf(result);
    }
}