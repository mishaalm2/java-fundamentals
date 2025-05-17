import java.util.Scanner;

public class RecursionSum {
    public static int sum(int n) {
        if (n == 1)
            return 1;
        else
            return n + sum(n - 1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.println("Sum from " + number + " to 1 is: " + sum(number));
    }
}
