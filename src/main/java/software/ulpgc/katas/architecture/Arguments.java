package software.ulpgc.katas.architecture;

import java.util.List;

public record Arguments(List<String> values) {
    public Arguments {
        values = List.copyOf(values);
    }

    public void requireCount(int expected) {
        if (values.size() != expected)
            throw new IllegalArgumentException(
                    "Número de parámetros esperado: " + expected + ".");
    }

    public int integer(int index, int minimum, int maximum) {
        int value;
        try {
            value = Integer.parseInt(values.get(index));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "El parámetro " + (index + 1) + " debe ser un entero.");
        }

        if (value < minimum || value > maximum)
            throw new IllegalArgumentException(
                    "El parámetro " + (index + 1) + " debe estar entre "
                            + minimum + " y " + maximum + ".");

        return value;
    }
}