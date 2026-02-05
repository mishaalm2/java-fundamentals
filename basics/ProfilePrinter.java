import java.sql.SQLOutput;
import java.util.Scanner;

public class ProfilePrinter {
    public static void main(String[] args) {

        double change = -19;
        int year = 2026;
        int quantity = 2;
        char grade = 'A';
        char symbol = '?';
        boolean isStudent = false;
        if (isStudent == true) {
            System.out.println("you are a student");
        } else
            System.out.println("you're are NOT a student");
        String name = "Mishaal";
        String food = "burger";
        String email = "me@example.com";
        System.out.println("Your email is " + email);
        System.out.println("your favorite food is: " + food);
        System.out.println("hello! " + name);
        System.out.println("------------------------");
        System.out.println("Your name is " + name + " and your favorite food is " + food + " and your email is " + email);
        System.out.println("the year is: " + year);
        int[] arr = {3, 5, 6, 11};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("-------------------------------");
        int[] numArray = {3, 5, 6, 11};
        for (int i = 0; i < numArray.length; i++) {
            System.out.println(numArray[i]);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String namee = scanner.nextLine();
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("What is your GPA? ");
        Double GPA = scanner.nextDouble();
        System.out.println("hello " + namee);
        System.out.println("Your age is " + age);
        System.out.println("Your GPA is " + GPA);
        System.out.println("are you a student? (true/false) ");
        Boolean isStudent1 = scanner.nextBoolean();
        if (isStudent1) {
            System.out.println("you are a student");
        } else {
            System.out.println("you're are NOT a student");
        }
        scanner.close();
        System.out.println("------------------------------------");

        double width = 0;
        double height = 0;
        double area = 0;

        Scanner input = new Scanner(System.in);
        System.out.println("Enter width");
        width = input.nextDouble();
        System.out.println("Enter height");
        height = input.nextDouble();

        area = width * height;
        System.out.println("The area is " + area);

        input.close();

    }
}
