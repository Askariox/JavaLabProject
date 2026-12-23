package ua.edu.lab1;

import java.util.Objects;
import java.util.Random;

public class RandomArrayGenerator {
    public static final int MAX_SIZE = 10_000;
    public static final int VALUE_BOUND = 100;
    private final Random random;

    public RandomArrayGenerator(Random random) {
        this.random = Objects.requireNonNull(random);
    }

    public int[] generate(int size) {
        if (size < 0 || size > MAX_SIZE) {
            throw new IllegalArgumentException("Size must be between 0 and " + MAX_SIZE);
        }
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = random.nextInt(VALUE_BOUND);
        }
        return values;
    }
}
