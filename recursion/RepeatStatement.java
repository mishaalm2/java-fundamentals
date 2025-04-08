import java.util.Scanner;

public class RepeatStatement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of times to repeat the statement: ");
        int n = scanner.nextInt();
        repeatStatement(n);
        System.out.println("Have a nice day.");
    }

    public static void repeatStatement(int n) {
        if (n <= 0) {
            return; 
        }
        System.out.println("This is a repeated statement "+n);
        repeatStatement(n - 1); 
    }
}
