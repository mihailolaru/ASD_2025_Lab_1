public class Fibonacci {
    // Method 1: Recursive implementation
    public long getFibRecursive(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        return getFibRecursive(n - 1) + getFibRecursive(n - 2);
    }

    // Method 2: Iterative implementation
    public void printFibIterative(int n) {
        int first = 0, second = 1;
        System.out.print("Iterative series: ");

        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}
