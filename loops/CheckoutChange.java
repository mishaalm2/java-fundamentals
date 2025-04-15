import java.util.Scanner;

public class CheckoutChange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of items: ");
        int itemCount = scanner.nextInt();
        double totalCost = 0;

        for (int i = 0; i < itemCount; i++) {
            System.out.print("Enter the price of item " + (i + 1) + ": ");
            double price = scanner.nextDouble();
            totalCost += price;
        }

        System.out.print("Enter the amount given by the customer: ");
        double amountGiven = scanner.nextDouble();
        double change = amountGiven - totalCost;

        System.out.println("Total cost: " + totalCost);
        System.out.println("Change to be returned: " + change);
        scanner.close();
    }
}
