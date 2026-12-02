package fizzbuzz;

import org.junit.jupiter.api.Test;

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
}
