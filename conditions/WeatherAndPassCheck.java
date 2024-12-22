import java.util.Scanner; 

public class WeatherAndPassCheck {

	public static void main(String[] args) {
		
		  int number = 7; 
	    
	        if (number > 5) {
	            System.out.println("The number is greater than 5.");
	        } 
	        else
	        {
	            System.out.println("The number is not greater than 5.");
	        }

	        boolean isRaining = true; 
	        boolean isSunny = false; 
	        boolean isWarm = true;  
	        
	        if (isRaining && isSunny) {
	            System.out.println("It's both raining and sunny. What a contradiction!");
	        }

	        
	        if (isRaining || isSunny) {
	            System.out.println("It's either raining or sunny.");
	        }

	        if (isWarm && (isRaining || isSunny)) {
	            System.out.println("It's warm and either raining or sunny.");
	            
	         
	            Scanner scanner = new Scanner(System.in); 

	            
	            System.out.print("\nEnter the student's final mark: ");
	            int finalMark = scanner.nextInt();

	            
	            if (finalMark >= 60) {
	                System.out.println("Result: Pass");
	            } else {
	                System.out.println("Result: Fail");
	            }

	            
	            scanner.close();

	            
	        }
	    }
	}
