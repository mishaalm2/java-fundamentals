public class SumOf2DArray {

    public static void main(String[] args) {
        int[][] numbers = {
                {1, 343, 35},
                {23, 45, 22},
                {123, 23, 5}
        };

        int sum = sum(numbers);
        System.out.println("The sum of the 2d array is: " + sum);
    }

    private static int sum(int[][] array) {
        int total = 0;

        for (int[] row : array) {
            for (int col : row) {
                total += col;
            }
        }

        return total;
    }

}
