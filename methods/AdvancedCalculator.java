public class AdvancedCalculator {
    
    // Method to add two numbers
    public static double add(double a, double b) {
        return a + b;
    }

    // Method to subtract two numbers
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method to multiply two numbers
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method to divide two numbers
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    // Method to calculate power
    public static double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Method to calculate square root
    public static double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot take square root of a negative number.");
        }
        return Math.sqrt(a);
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Welcome to the Advanced Calculator!");

        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1) Add");
            System.out.println("2) Subtract");
            System.out.println("3) Multiply");
            System.out.println("4) Divide");
            System.out.println("5) Power");
            System.out.println("6) Square Root");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Thanks for using the calculator. Goodbye!");
                break;
            }

            double num1 = 0, num2 = 0;

            if (choice == 6) {
                System.out.print("Enter number: ");
                num1 = scanner.nextDouble();
            } else {
                System.out.print("Enter first number: ");
                num1 = scanner.nextDouble();
                System.out.print("Enter second number: ");
                num2 = scanner.nextDouble();
            }

            try {
                double result = 0;
                switch (choice) {
                    case 1: result = add(num1, num2); break;
                    case 2: result = subtract(num1, num2); break;
                    case 3: result = multiply(num1, num2); break;
                    case 4: result = divide(num1, num2); break;
                    case 5: result = power(num1, num2); break;
                    case 6: result = squareRoot(num1); break;
                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
