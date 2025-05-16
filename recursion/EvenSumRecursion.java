import java.util.Scanner;
public class EvenSumRecursion {
    public static int sumEvenNumbers(int n) {
        if (n == 0) {
            return 0; 
        } else {
            return n + sumEvenNumbers(n - 2); 
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an even number: ");
        int number = input.nextInt();
        if (number % 2 != 0) {
            System.out.println("The number is not even.");
        } else {
            int result = sumEvenNumbers(number);
            System.out.println("The sum is: " + result);
        }
        input.close();
    }
}
