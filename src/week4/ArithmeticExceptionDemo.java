package week4;

public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        int a = 20, b = 0;
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero! (" + e.getMessage() + ")");
        }
        System.out.println("Program completed safely.");
    }
}