import java.util.Scanner;
public class EvenSumRecursion {
    public static int sumEven(int num) {
        if (num == 0) {
            return 0; 
        } else {
            return num + sumEven(num - 2); 
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an even number: ");
        int number = input.nextInt();
        if (number % 2 != 0) {
            System.out.println("Please enter an even number.");
        } else {
            int result = sumEven(number);
            System.out.println("The sum of even numbers from " + number + " to 0 is: " + result);
        }
        input.close();
    }
}

//Mishaal.Khalid.Munshi
