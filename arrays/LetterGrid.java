public class LetterGrid {
    public static void main(String[] args) {
       
        char[][] letters = {
            {'A', 'B', 'C'},
            {'D', 'E', 'F'},
            {'G', 'H', 'I'}
        };

       
        System.out.println("Elements of the 2D character array:");
        for (int i = 0; i < letters.length; i++) {
            for (int j = 0; j < letters[i].length; j++) {
                System.out.print(letters[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}
