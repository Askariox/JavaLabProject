package ua.edu.lab1;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RandomArrayGeneratorTest {
    @Test
    void generatesRequestedNumberOfValues() {
        int[] values = new RandomArrayGenerator(new Random(42)).generate(5);
        assertEquals(5, values.length);
        for (int value : values) {
            assertTrue(value >= 0 && value < RandomArrayGenerator.VALUE_BOUND);
        }
    }

    @Test
    void acceptsEmptyArray() {
        assertArrayEquals(new int[0], new RandomArrayGenerator(new Random(42)).generate(0));
    }

    @Test
    void rejectsInvalidSizes() {
        var generator = new RandomArrayGenerator(new Random(42));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(-1));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(RandomArrayGenerator.MAX_SIZE + 1));
    }

    @Test
    void sameSeedProducesSameArray() {
        assertArrayEquals(new RandomArrayGenerator(new Random(42)).generate(8),
                new RandomArrayGenerator(new Random(42)).generate(8));
    }
}
