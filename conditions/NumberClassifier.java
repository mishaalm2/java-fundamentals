import java.util.Scanner;

public class NumberClassifier  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        
        // Check for zero
        if (number == 0) {
            System.out.println("It is zero.");
        } else {
            // Check for positive numbers
            if (number > 0) {
                if (number < 10) {
                    System.out.println("It is a single-digit positive number.");
                } else {
                    System.out.println("It is a double-digit or more positive number.");
                }
            } 
           
        
        scanner.close();
        }
    }
}
