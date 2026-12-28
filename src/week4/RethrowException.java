package week4;

public class RethrowException {
    static void process() {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Logging error in process(): " + e);
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Handled rethrown exception in main(): " + e.getMessage());
        }
    }
}