public class Functions {
    // Function to add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Function to subtract two integers
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Function to multiply two integers
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Function to divide two integers
    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero");
            return 0;
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 10;

        System.out.println("Addition: " + add(num1, num2));
        System.out.println("Subtraction: " + subtract(num1, num2));
        System.out.println("Multiplication: " + multiply(num1, num2));
        System.out.println("Division: " + divide(num1, num2));
    }
}
