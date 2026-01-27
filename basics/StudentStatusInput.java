import java.util.Scanner;

public class StudentStatusInput {
	public static void main(String[]args) {
		
	Scanner x = new Scanner(System.in);
	
	System.out.println("what is your name: ");
	
	String name = x.nextLine();
	
	System.out.println("Your name is: " + name);
	
	System.out.println("are you a student? (true/false) " );
	Boolean isStudent = x.nextBoolean();
	
	if(isStudent) {
	System.out.println("you are a student!");
	}
	else
	{
		
		System.out.println("you are NOT a student!");
	
	
	}
}
}
