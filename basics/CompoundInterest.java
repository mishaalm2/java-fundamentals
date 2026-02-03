import java.util.Scanner;
public class CompoundInterest {

	public static void main(String[] args) {

		
	Scanner o = new Scanner(System.in);
	
	double principal;
	double rate;
	int timesCompounded;
	int years;
	double amount;
	
	
	System.out.println("Enter the principal amount: ");
	principal = o.nextDouble();
	
	System.out.println("Enter the interest rate: ");
	rate = o.nextDouble() / 100;
	
	System.out.println("Enter the number of times compounded yearly: ");
	timesCompounded = o.nextInt();
	
	System.out.println("Enter the number of years: ");
	years = o.nextInt();
	
	
	amount = principal * Math.pow(1 + rate / timesCompounded,timesCompounded * years);
	
	System.out.println("The amount after: " + years + " is: $" + amount);
	
	o.close();
	}

}
