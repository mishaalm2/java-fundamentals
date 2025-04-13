import java.util.Scanner;

public class RecursionBasics {

    // Ex1: Repeat a statement n times
    public static void repeatStatement(int n) {
        if (n > 0) {
            System.out.println("This is a repeated statement.");
            repeatStatement(n - 1);
        } else {
            System.out.println("Have a nice day.");
        }
    }

    // Ex2: Calculate factorial of a number
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }

    // Ex3: Print range of integers
    public static void printRange(int start, int end) {
        if (start <= end) {
            System.out.print(start + " ");
            printRange(start + 1, end);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ex1
        System.out.print("Enter the number of times to repeat the statement: ");
        int times = scanner.nextInt();
        repeatStatement(times);

        // Ex2
        System.out.print("Enter a number to calculate its factorial: ");
        int number = scanner.nextInt();
        System.out.println("Factorial of " + number + " is: " + factorial(number));

        // Ex3
        System.out.print("Enter the start of the range: ");
        int start = scanner.nextInt();
        System.out.print("Enter the end of the range: ");
        int end = scanner.nextInt();
        System.out.print("The range is: ");
        printRange(start, end);

        scanner.close();
    }
}
