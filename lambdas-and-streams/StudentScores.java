import java.util.stream.IntStream; 
public class StudentScores {
    public static void main(String[] args) {
        int[] scores = {95, 82, 67, 50, 73, 88, 45};     
        IntStream.of(scores)
        
        	.filter(score -> score >= 60)
            .mapToObj(score -> (score >= 60) ? "PASS" : "FAIL") 
            .forEach(x -> System.out.println("Result: " + x));
            
    }
}
