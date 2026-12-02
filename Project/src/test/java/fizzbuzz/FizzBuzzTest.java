package fizzbuzz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {
    @Test
    void returnsNumberAsTextForOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    void returnsFizzForThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void returnsBuzzForFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void returnsFizzBuzzForFifteen() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void printsFizzBuzzFromOneThroughOneHundred() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            FizzBuzz.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        List<String> actual = output.toString(StandardCharsets.UTF_8).lines().toList();
        List<String> expected = IntStream.rangeClosed(1, 100)
                .mapToObj(FizzBuzz::convert)
                .toList();

        assertEquals(100, actual.size(), "Expected one line for each number from 1 through 100");
        assertEquals(expected, actual);
    }
}
