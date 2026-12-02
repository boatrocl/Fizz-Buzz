package fizzbuzz;

public final class FizzBuzz {
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    private FizzBuzz() {
    }

    public static void main(String[] args) {
        // The GREEN step will print the sequence here.
    }

    public static String convert(int number) {
        String result = "";
        if (isMultipleOf(number, FIZZ_DIVISOR)) {
            result += FIZZ;
        }
        if (isMultipleOf(number, BUZZ_DIVISOR)) {
            result += BUZZ;
        }
        return result.isEmpty() ? String.valueOf(number) : result;
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}
