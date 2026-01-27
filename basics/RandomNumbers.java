import java.util.Random;
public class RandomNumbers {

	public static void main(String[] args) {
		
Random k = new Random();

int number1;
int number2;
int number3;
boolean isHeads;

number1 = k.nextInt(1, 7);
number2 = k.nextInt(1, 7);
number3 = k.nextInt(1, 7);

isHeads = k.nextBoolean();

System.out.println(number1);
System.out.println(number2);
System.out.println(number3);

if(isHeads) {
System.out.println("HEADS!");
}

	else {
		System.out.println("TAILS!");
		
	}
	}
}
