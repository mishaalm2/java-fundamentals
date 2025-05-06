import java.util.Scanner;

public class EnumsAndOverloading {

    // ========== ENUM SECTION ==========
    enum Suit {
        CLUBS("black"), DIAMONDS("red"), HEARTS("red"), SPADES("black");

        private final String color;

        private Suit(String suitColor) {
            color = suitColor;
        }

        public String getColor() {
            return color;
        }
    }

    // ========== DOLLAR FORMAT HANDLING ==========
    public static void write(double amount) {
        if (amount >= 0) {
            System.out.print('$');
            writePositive(amount);
        } else {
            double positiveAmount = -amount;
            System.out.print('$');
            System.out.print('-');
            writePositive(positiveAmount);
        }
    }

    private static void writePositive(double amount) {
        int allCents = (int)(Math.round(amount * 100));
        int dollars = allCents / 100;
        int cents = allCents % 100;

        System.out.print(dollars);
        System.out.print('.');
        if (cents < 10) {
            System.out.print('0');
        }
        System.out.print(cents);
    }

    public static void writeln(double amount) {
        write(amount);
        System.out.println();
    }

    // ========== OVERLOAD SECTION ==========
    public static double getAverage(double first, double second) {
        return (first + second) / 2.0;
    }

    public static double getAverage(double first, double second, double third) {
        return (first + second + third) / 3.0;
    }

    public static char getAverage(char first, char second) {
        return (char)(((int)first + (int)second) / 2);
    }

    // ========== MAIN ==========
    public static void main(String[] args) {
        try (Scanner keyboard = new Scanner(System.in)) {
			// --- Test DollarFormat with user input ---
			double amount;
			String response;

			System.out.println("Testing write():");

			do {
			    System.out.print("Enter a value of type double: ");
			    amount = keyboard.nextDouble();
			    write(amount);
			    System.out.println();
			    System.out.print("Test again? ");
			    response = keyboard.next();
			} while (response.equalsIgnoreCase("yes"));
		}

        System.out.println("End of dollar format test.\n");

        // --- Test Overload methods ---
        double avg1 = getAverage(40.0, 50.0);
        double avg2 = getAverage(1.0, 2.0, 3.0);
        char avg3 = getAverage('a', 'c');

        System.out.println("average1 = " + avg1);
        System.out.println("average2 = " + avg2);
        System.out.println("average3 = " + avg3);
        System.out.println();

        // --- Test Enum ---
        Suit cardSuit = Suit.CLUBS;
        System.out.println("Enum Testing:");
        System.out.println(cardSuit.ordinal());
        System.out.println(cardSuit.equals(Suit.CLUBS));
        System.out.println(cardSuit.compareTo(Suit.CLUBS));
        System.out.println(Suit.valueOf("CLUBS"));
        System.out.println(Suit.valueOf(cardSuit.toString()));
        System.out.println(cardSuit.getColor());
        System.out.println(cardSuit.toString());
    }
}
