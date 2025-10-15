public class ArrayRowLengths {
    public static void main(String[] args) {
        int[][] numbers = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };

        int sum = 0;

        System.out.println("--- Array Contents ---");

        for (int[] row : numbers) {
            for (int value : row) {
                System.out.print(value + "\t");
                sum += value;
            }
            System.out.println();
        }

        System.out.println("\nThe sum of all values is: " + sum);
    }
}
