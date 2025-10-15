public class DataProcessor {

    public static Integer stringToInteger(String input) {
        return Integer.valueOf(input);
    }

    public static int getDecimal(String input, int radix) {
        return Integer.parseInt(input, radix);
    }

    public static String toHexidecimal(int value) {
        return Integer.toHexString(value);
    }

    public static boolean isAlphaNumeric(char c) {
        return Character.isLetterOrDigit(c);
    }

    public static boolean isWhitespace(char c) {
        return Character.isSpaceChar(c);
    }

    public static char toLower(char c) {
        return Character.toLowerCase(c);
    }

    public static char toUpper(char c) {
        return Character.toUpperCase(c);
    }
}
