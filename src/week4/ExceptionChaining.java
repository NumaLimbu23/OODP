package week4;

public class ExceptionChaining {
    static void performTask() throws Exception {
        try {
            int x = 10 / 0;
            System.out.println(x);
        } catch (ArithmeticException cause) {
            throw new Exception("Task failed due to a math error", cause);
        }
    }

    public static void main(String[] args) {
        try {
            performTask();
        } catch (Exception e) {
            System.out.println("Outer exception: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause());
        }
    }
}