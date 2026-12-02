package fizzbuzz;

public final class FizzBuzz {
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    private FizzBuzz() {
    }

    public static String convert(int number) {
        if (isMultipleOf(number, FIZZ_DIVISOR) && isMultipleOf(number, BUZZ_DIVISOR)) {
            return FIZZ + BUZZ;
        }
        if (isMultipleOf(number, FIZZ_DIVISOR)) {
            return FIZZ;
        }
        if (isMultipleOf(number, BUZZ_DIVISOR)) {
            return BUZZ;
        }
        return String.valueOf(number);
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}
