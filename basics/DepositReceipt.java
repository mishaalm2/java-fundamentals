import java.util.Scanner;
public class DepositReceipt extends CompoundInterest{

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		String name;
		int clientID;
		int amount;
		
		System.out.println("Enter client's name: ");
		name = scanner.nextLine();
		System.out.println("Enter clident's ID");
		clientID = scanner.nextInt();
		System.out.println("Enter the amount you'd like to deposit: ");
		amount = scanner.nextInt();
		
		System.out.println("\nThe amount you have deposited is: " + amount + "$!");		
				
	    System.out.println("\nPlease claim your cash from the atm :) ");
		
	scanner.close();
			}

		}
