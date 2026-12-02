package fizzbuzz;

public final class FizzBuzz {
    private FizzBuzz() {
    }

    public static String convert(int number) {
        if (number % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(number);
    }
}
