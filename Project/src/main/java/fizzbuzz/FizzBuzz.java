package fizzbuzz;

public final class FizzBuzz {
    private static final int FIRST_NUMBER = 1;
    private static final int LAST_NUMBER = 100;
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    private FizzBuzz() {
    }

    public static void main(String[] args) {
        for (int number = FIRST_NUMBER; number <= LAST_NUMBER; number++) {
            System.out.println(convert(number));
        }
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
