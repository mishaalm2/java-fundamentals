import java.util.Scanner;
public class CafeDiscount {
    public static void main(String[] args) {

        Scanner m = new Scanner(System.in);

        boolean isStudent = true;
        boolean isProfessor = true;
        double price;

        System.out.println(" -CAFE DISCOUNT FOR STUDENTS- ");
        System.out.println("Are you a student: ( true / false) ");
        isStudent = m.nextBoolean();
        System.out.println("Are you a professor: ( true / false ) ");
        isProfessor = m.nextBoolean();
        System.out.println("Enter the price: ");
        price = m.nextInt();
        if (isStudent) {
            System.out.println("YOU GET A 50% DISCOUNT! ");
            price *= 0.5;

        } else if (isProfessor){
            System.out.println("You did NOT get a discount.");
            price *= 1.0;

        }else{
            System.out.println("WRONG INPUT INFORMATION!");
        }
        System.out.println("The price is: " + price + "$!");

        m.close();

    }
}
