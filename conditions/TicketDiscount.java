import java.util.Scanner;
public class TicketDiscount {

	public static void main(String[] args) {

		Scanner m = new Scanner(System.in);
		
		boolean isStudent = true;
		boolean isSenior;	
		double price = 9.99;
		
		System.out.println("are you a student? (true / false) ");
		isStudent = m.nextBoolean();
		
		System.out.println("isSenior (true / false) ");
		isSenior = m.nextBoolean();
		
		System.out.println("price");
		price = m.nextDouble();
		
		if(isStudent) {

			System.out.println("You get a student discount of 50%! ");
			price *= 0.5;
		}
		else {
			price *=1;
			
		}
		System.out.println("The price of a ticket is: "+ price + "$");
	}

}
