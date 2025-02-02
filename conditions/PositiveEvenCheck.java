import java.util.Scanner;

public class PositiveEvenCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter an integer value
        System.out.print("Please enter an integer: ");

        // Read the integer value from the keyboard
        int number = scanner.nextInt();

        // Check if the number is positive and odd
        if (number > 0 && number % 2 == 0) {
            // Print if the number is both positive and odd
            System.out.println("The number is positive and even.");
        } else {
            // Print if the number is not both positive and odd
            System.out.println("The number is not positive and even.");
        }

        // Close the scanner
        scanner.close();
    }
}
