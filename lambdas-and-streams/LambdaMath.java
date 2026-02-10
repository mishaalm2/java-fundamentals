public class LambdaMath {
    public static int applyOperation(int a, int b, MathOperation oop) {
        return oop.op(a, b);
    }
    public static void main(String[] args) {
        
        int sum = applyOperation(10, 5, (a, b) -> a + b);
        System.out.println("Addition Result: " + sum);

        int diff = applyOperation(10, 5, (a, b) -> a - b);
        System.out.println("Subtraction Result: " + diff);

        int product = applyOperation(10, 5, (a, b) -> a * b);
        System.out.println("Multiplication Result: " + product);
        
    }
}
