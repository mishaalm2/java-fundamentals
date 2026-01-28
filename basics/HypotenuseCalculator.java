import java.util.Scanner;
public class HypotenuseCalculator {

	public static void main(String[] args) {
	
		Scanner m = new Scanner(System.in);
	
		double a;
		double b;
		double c;
		
		System.out.println("Enter the length of side A: ");
		a = m.nextDouble();
		
		System.out.println("Enter the length of B: ");
		b = m.nextDouble();
		
		System.out.println(a);
		System.out.println(b);
		
		c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
		System.out.println(c);
		
		
		m.close();
		
		
		
}
}
