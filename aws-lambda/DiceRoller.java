
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import java.util.Map;
import java.util.Random;

public class DiceRoller implements RequestHandler<Map<String, Object>, String> {
    @Override
    public String handleRequest(Map<String, Object> event, Context context) {
        int roll = new Random().nextInt(6) + 1;
        return "{\"message\": \"Dice rolled successfully!\", \"result\": " + roll + "}";
    }
}
