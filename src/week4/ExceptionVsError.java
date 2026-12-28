package week4;

public class ExceptionVsError {
    static void causeError() {
        causeError();
    }

    public static void main(String[] args) {
        // Exception: recoverable
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: " + e);
        }

        // Error: serious JVM-level problem
        try {
            causeError();
        } catch (StackOverflowError e) {
            System.out.println("Caught Error: " + e.getClass().getSimpleName());
        }

        System.out.println("Program continues after handling.");
    }
}