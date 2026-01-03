public final class Factorial {

    private Factorial() {
        throw new AssertionError("Utility class - prevent instantiation");
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }
}