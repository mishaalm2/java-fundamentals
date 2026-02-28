import java.util.Scanner;
public class LicensePlateBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String plate;
        String number;
        int price;

        System.out.println("what are the letters of the plate? " +
                "\n ( YOU CAN ONLY ADD THREE LETTERS ) ");
        plate = scanner.nextLine();

        System.out.println("what are the numbers of the plate? " +
                "\n ( YOU CAN ONLY ADD THREE NUMBERS ) ");
        number = scanner.nextLine();

        System.out.println("what is the price of the plate? ");
        price = scanner.nextInt();

        System.out.println("\n---THE RESULTS---");
        System.out.println("your new plate is: " + "[ " + plate + " | " + number + " ]");
        System.out.println("The price is: " + price + "k");

    }
}
