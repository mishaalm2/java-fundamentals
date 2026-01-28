import java.util.Scanner;
public class StringMethods {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		
		
		String name = "MISHAAL KHALID";
		int length = name.length();
		
		char letter = name.charAt(8);
		
		int index = name.indexOf("L");
		
		System.out.println("The full length is: " +length + "\n");
		length = scanner.nextInt();
		System.out.println("The letter is: " +letter + "\n");
		letter = scanner.next().charAt(0);
		
		System.out.println("The index is: " + index + "\n");
		
	}

}
