import java.util.Scanner;

public class NumberAndWeekdayClassifier{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user to choose which exercise to execute
        System.out.println("Choose an exercise to run:");
        System.out.println("1. Exercise 1");
        System.out.println("2. Exercise 2");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            // Exercise 1
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            if (number > 0) {
                if (number < 10) {
                    System.out.println("It is a single-digit positive number.");
                } else {
                    System.out.println("It is a double-digit or more positive number.");
                }
            } else if (number < 0) {
                if (number % 5 == 0) {
                    System.out.println("It is a negative number divisible by 5.");
                } else {
                    System.out.println("It is a negative number but not divisible by 5.");
                }
            } else {
                System.out.println("It is zero.");
            }
        } else if (choice == 2) {
            // Exercise 2
            System.out.print("Enter a day number (1-7): ");
            int day = scanner.nextInt();

            switch (day) {
                case 1: // Fall through
                case 2:
                case 3:
                case 4:
                case 5:
                    System.out.println("It is a weekday.");
                    break;
                case 6: // Fall through
                case 7:
                    System.out.println("It is a weekend day.");
                    break;
                default:
                    System.out.println("Invalid day.");
                    break;
            }
        } else {
            System.out.println("Invalid choice. Please run the program again and choose 1 or 2.");
        }

        scanner.close();
    }
}
