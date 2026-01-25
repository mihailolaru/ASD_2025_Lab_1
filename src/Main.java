import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        /* Pr. 1 Factorial of a number */
//        try (Scanner sc = new Scanner(System.in)) {
//            IO.print("Enter n = ");
//            int n = sc.nextInt();
//
//            long result = Factorial.factorial(n);
//            IO.println("Factorial of " + n + " is " + result);
//        }

        /* Pr. 2 Fibonacci */
//        Scanner sc = new Scanner(System.in);
//        Fibonacci algo = new Fibonacci();
//
//        System.out.print("Enter n: ");
//        int n = sc.nextInt();

        // 1. Simple call for Recursive
//        System.out.print("Recursive series: ");
//        for (int i = 0; i < n; i++) {
//            System.out.print(algo.getFibRecursive(i) + " ");
//        }
//        System.out.println();

        // 2. Call for Iterative
//        algo.printFibIterative(n);

        /* Pr 3 Combinatorics */
        Scanner sc = new Scanner(System.in);
        Combinatorics logic = new Combinatorics();

        System.out.print("Enter n (totalElements): ");
        int totalElements = sc.nextInt();

        System.out.print("Enter m (subsetSize): ");
        int subsetSize = sc.nextInt();

        // Logic calls
        long permutations = logic.factorial(totalElements);
        long comb = logic.combinations(totalElements, subsetSize);
        long arr = logic.arrangements(totalElements, subsetSize);

        System.out.println("Number of permutations (P): " + permutations);
        System.out.println("Number of combinations (C): " + comb);
        System.out.println("Number of arrangements (A): " + arr);
    }
}
