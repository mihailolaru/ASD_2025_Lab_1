import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Factorial of a number
        try (Scanner sc = new Scanner(System.in)) {
            IO.print("Enter n = ");
            int n = sc.nextInt();

            long result = Factorial.factorial(n);
            IO.println("Factorial of " + n + " is " + result);
        }
    }
}
