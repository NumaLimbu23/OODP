package week4;

public class FinallyBlockDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try block.");
            int data = 25 / 0;
            System.out.println(data);
        } catch (ArithmeticException e) {
            System.out.println("Inside catch block: " + e);
        } finally {
            System.out.println("Inside finally block: Always executes!");
        }
    }
}