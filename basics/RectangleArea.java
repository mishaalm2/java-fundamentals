import java.util.Scanner;

public class RectangleArea {

	public static void main(String[] args) {
		
	double width = 0;
	double height = 0;
	double area = 0;
	
	
	Scanner scanner = new Scanner(System.in);
	
	
	System.out.println("Enter the width ");
	width = scanner.nextDouble();
	
	System.out.println("Enter the height ");
	height = scanner.nextDouble();
	
	area = width * height;
		
	System.out.println("the area equals: " + area + "cm");
		
		
		
scanner.close();


	}

}
