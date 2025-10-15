import java.util.ArrayList;

public class DataProcessorTest {

    public static void main(String[] args) {
        System.out.println("--- Part A: Numeric Conversions ---");

        Integer intObject = DataProcessor.stringToInteger("255");
        System.out.println("stringToInteger(\"255\"): " + intObject);

        int binaryVal = DataProcessor.getDecimal("1010", 2);
        System.out.println("getDecimal(\"1010\", 2): " + binaryVal);

        int hexVal = DataProcessor.getDecimal("FF", 16);
        System.out.println("getDecimal(\"FF\", 16): " + hexVal);

        String hexString = DataProcessor.toHexidecimal(4095);
        System.out.println("toHexidecimal(4095): " + hexString);

        System.out.println("\n--- Part B: Character Testing ---");

        System.out.println("isAlphaNumeric('a'): " + DataProcessor.isAlphaNumeric('a'));
        System.out.println("isAlphaNumeric('5'): " + DataProcessor.isAlphaNumeric('5'));
        System.out.println("isAlphaNumeric('$'): " + DataProcessor.isAlphaNumeric('$'));

        System.out.println("isWhitespace(' '): " + DataProcessor.isWhitespace(' '));
        System.out.println("isWhitespace('@'): " + DataProcessor.isWhitespace('@'));

        System.out.println("toLower('X'): " + DataProcessor.toLower('X'));
        System.out.println("toUpper('y'): " + DataProcessor.toUpper('y'));

        System.out.println("\n--- Part C: Autoboxing and Unboxing ---");

        ArrayList<Double> prices = new ArrayList<Double>();

        double p1 = 9.99;
        prices.add(p1);
        prices.add(4.50);
        System.out.println("Autoboxing complete. List: " + prices);

        double retrievedPrice = prices.get(0);
        System.out.println("Retrieved and Unboxed: " + retrievedPrice);
    }
}
