package week4;

public class FinallyWithReturn {
    static int testReturn() {
        try {
            System.out.println("Inside try block.");
            return 10;
        } catch (Exception e) {
            System.out.println("Inside catch block.");
            return 20;
        } finally {
            System.out.println("Inside finally block (runs before return).");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned value: " + testReturn());
    }
}