import java.util.Scanner;

public class LoopPatterns {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 2. While loop to print numbers from 1 to 5
        System.out.println("While loop output:");
        int count = 1;
        while (count <= 5) {
            System.out.println(count);
            count++;
        }
        System.out.println();

        // 3. Do-while loop for user input
        int userInput;
        do {
            System.out.print("Enter a number between 1 and 10 (inclusive): ");
            userInput = scanner.nextInt();
        } while (userInput < 1 || userInput > 10);
        System.out.println("Valid input received: " + userInput);
        System.out.println();

        // 4. For loop to calculate sum of numbers from 1 to 10
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers from 1 to 10: " + sum);
        System.out.println();

        // Even numbers printer
        System.out.print("Enter a positive integer for even numbers: ");
        int evenLimit = scanner.nextInt();
        if (evenLimit > 0) {
            System.out.print("Even numbers up to " + evenLimit + ": ");
            int evenNum = 2;
            while (evenNum <= evenLimit) {
                System.out.print(evenNum + " ");
                evenNum += 2;
            }
            System.out.println();
        } else {
            System.out.println("Please enter a positive integer greater than 0.");
        }
        System.out.println();

        // Sum calculator using do-while
        System.out.print("Enter a positive integer for sum calculation: ");
        int sumLimit = scanner.nextInt();
        int sumTotal = 0;
        int current = 1;
        do {
            sumTotal += current;
            current++;
        } while (current <= sumLimit);
        System.out.println("Sum of numbers up to " + sumLimit + ": " + sumTotal);
        System.out.println();

        // Multiplication table
        System.out.print("Enter a positive integer for multiplication table: ");
        int tableNumber = scanner.nextInt();
        System.out.println("Multiplication Table for " + tableNumber + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(tableNumber + " x " + i + " = " + (tableNumber * i));
        }
        System.out.println();

        // Right-angled triangle pattern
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
