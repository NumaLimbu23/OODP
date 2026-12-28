package week4;

public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try block started.");
            try {
                int a = 10 / 0;
                System.out.println(a);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: " + e);
            }

            int[] arr = new int[2];
            arr[5] = 99;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: " + e);
        }
        System.out.println("Execution finished.");
    }
}