import java.util.Scanner;

public class AgeAndColorInput {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter you age: ");
		int age = scanner.nextInt();
	scanner.nextLine();
	
	
	System.out.println("Enter your favorite color: ");
	String color = scanner.nextLine();
	
	System.out.println("Your age is: " + age);
	System.out.println("Your favorite color is: " + color);
	
	scanner.close();
		
		
		
		
		
		
		
		
		
	}
}
