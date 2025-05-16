import java.util.Scanner;
public class FactorialCalculator {
    public static int factorial(int n) {
        if (n == 0) {
            return 1;  // Base case
        } else {
            return n * factorial(n - 1);  // Recursive call
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ask user for input
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        // Call the recursive method and print the result
        int result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
        
        input.close();
    }
}
