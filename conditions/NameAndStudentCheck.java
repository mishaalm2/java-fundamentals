import java.util.Scanner;
public class NameAndStudentCheck {

	public static void main(String[] args) {
		
		String name; 
		boolean isStudent;
		
	Scanner m = new Scanner(System.in);
	
	System.out.println("Enter your name: ");
	name = m.nextLine();

	System.out.println("Are you a student? (true/false) ");
	isStudent = m.nextBoolean();
	
	if(isStudent) {
		System.out.println("\nyou are a student! ");
	}
	else {
		System.out.println("\nYou are NOTTTT a student!!!");
	}
	
	if(name.isEmpty()) {
	
		System.out.println("You did not enter your name");
	}
	else {
		System.out.println("Hello "+ name+ "!");
	}

	}
}
