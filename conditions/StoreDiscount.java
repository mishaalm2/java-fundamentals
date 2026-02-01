import java.sql.SQLOutput;
import java.util.Scanner;
public class StoreDiscount {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isStudent = true;
        boolean isSenior = true;
        double price;

        System.out.println("are you a student? ( true / false ) ");
        isStudent = scanner.nextBoolean();
        System.out.println("are you a senior? ( true / false ) ");
        isSenior = scanner.nextBoolean();
        System.out.println("price: ");
        price = scanner.nextDouble();

        if (isStudent) {

            System.out.println("You get a student discount of 50%! ");
            price *= 0.5;
        } else if (isSenior) {
            System.out.println("There are no discounts for seniors.");
            price *= 1;
    }else
    {
        System.out.println("get out the store!");
    }
     System.out.println("The price of a ticket is: " + price + "$");
    }
}
