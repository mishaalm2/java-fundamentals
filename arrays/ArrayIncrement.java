public class ArrayIncrement {
    public static void main(String[] args) {
        double[] numbers = {10.5, 20.0, 30.5};
        // Step 3: Loop through the array and add 10 to each number
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] + 10;
        }
        for (double number : numbers) {
            System.out.println(number);
        }
    }
}
