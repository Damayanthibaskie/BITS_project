import java.util.Scanner;

public class Factorial {

    // Recursive method to find factorial
    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Display factorial
        System.out.println("Factorial of " + num + " is: " + factorial(num));

        sc.close();
    }
}

