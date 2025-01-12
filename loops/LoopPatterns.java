import java.util.Scanner;

public class LoopPatterns {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 2: While Statement
        System.out.println("Step 2: While Statement");
        int count = 1;
        while (count <= 5) {
            System.out.println(count);
            count++;
        }

        // Step 3: Do-while Statement
        System.out.println("\nStep 3: Do-while Statement");
        int userNumber;
        do {
            System.out.print("Enter a number between 1 and 10: ");
            userNumber = scanner.nextInt();
        } while (userNumber < 1 || userNumber > 10);
        System.out.println("You entered: " + userNumber);

        // Step 4: For Statement
        System.out.println("\nStep 4: For Statement");
        int sum = 0;
        for (int i = 1; i <= userNumber; i++) {
            sum += i;
        }
        System.out.println("The sum of numbers from 1 to 10 is: " + sum);

        // Exercise 1
        System.out.println("\nExercise 1: While Loop for Even Numbers");
        System.out.print("Enter a positive integer: ");
        int input = scanner.nextInt();
        int even = 2;
        System.out.print("Even numbers: ");
        while (even <= input) {
            System.out.print(even + " ");
            even += 2;
        }
        System.out.println();

        // Exercise 2
        System.out.println("\nExercise 2: Do-while Loop for Sum");
        System.out.print("Enter a positive integer: ");
        input = scanner.nextInt();
        int total = 0; // Reset the total variable
        int current = input; // Start summing from the entered number
        do {
            total += current; // Add the current number to the total
            current++; // Increment the current number
        } while (current <= 10); // Stop at 10
        System.out.println("Sum of numbers from " + input + " to 10: " + total);

        // Exercise 3
        System.out.println("\nExercise 3: For Loop for Multiplication Table");
        System.out.print("Enter a positive integer: ");
        input = scanner.nextInt();
        System.out.println("Multiplication table for " + input + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(input + " x " + i + " = " + (input * i));
        }

        // Exercise 4
        System.out.println("\nExercise 4: Nested Loop for Right-Angled Triangle");
        System.out.print("Enter the height of the triangle: ");
        int height = scanner.nextInt();
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // Close the scanner
        scanner.close();
    }
}
