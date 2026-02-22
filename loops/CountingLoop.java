import java.util.Scanner;

public class CountingLoop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("how many times do you want to loop: ");
        int max = scanner.nextInt();

        for(int i = 1;i < max;i++) {
            System.out.println(i);
        }
        scanner.close();
    }
}
