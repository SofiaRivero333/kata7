package software.ulpgc.katas.architecture.commands;

import software.ulpgc.katas.architecture.Arguments;
import software.ulpgc.katas.architecture.Command;

public class MediaCommand implements Command {
    @Override
    public String execute(Arguments arguments) {
        arguments.requireCount(2);
        int a = arguments.integer(0, -1000000, 1000000);
        int b = arguments.integer(1, -1000000, 1000000);

        return String.valueOf((a + b) / 2.0);
    }
}