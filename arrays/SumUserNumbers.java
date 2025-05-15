import java.util.Scanner;  // To read user input

public class SumUserNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user how many numbers they want to enter
        System.out.print("How many numbers do you want to sum? ");
        int size = input.nextInt();

        // Create an array with the specified size
        int[] numbers = new int[size];

        // Ask the user to enter the numbers one by one
        System.out.println("Enter " + size + " numbers:");

        // Variable to store the total sum
        int sum = 0;

        // Loop through each position in the array
        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt(); // Store user input in the array
            sum = sum + numbers[i];       // Add the number to the sum
        }

        // Display the total sum
        System.out.println("The total sum is: " + sum);
    }
}
