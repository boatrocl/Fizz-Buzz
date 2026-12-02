package fizzbuzz;

public final class FizzBuzz {
    private static final int FIZZ_DIVISOR = 3;
    private static final String FIZZ = "Fizz";

    private FizzBuzz() {
    }

    public static String convert(int number) {
        if (isMultipleOf(number, FIZZ_DIVISOR)) {
            return FIZZ;
        }
        if (isMultipleOf(number, 5)) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}
