import java.util.stream.IntStream; 
import java.util.Scanner;
public class LambdaOperations {
    public static void main(String[] args) {
        int[] scores = {95, 82, 67, 50, 73, 88, 45};

        
        Scanner c = new Scanner(System.in);
        
        
        IntStream.of(scores)
        
            .mapToObj(score -> (score >= 60) ? "PASS" : null) 

            .forEach(x -> System.out.println("Result: " + x));
            
    }
}
