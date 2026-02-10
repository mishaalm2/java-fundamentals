public class MathEquations {
    public static int applyEquation(int a, int b, MathCalculation eq) {
        return eq.math(a, b);
    }

    public static void main(String[] args) {


        int sum = applyEquation(10, 5, (a, b) -> a + b);
        System.out.println("Addition Result: " + sum );

        int diff = applyEquation(10, 5, (a, b) -> a - b);
        System.out.println("Addition Result: " + diff );

        int dumm = applyEquation(10, 5, (a, b) -> a * b);
        System.out.println("Addition Result: " + dumm );



    }
    }
