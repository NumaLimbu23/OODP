package week4;

public class MultiCatchSyntax {
    public static void main(String[] args) {
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[4]);
            int x = 10 / 0;
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught using multi-catch: " + e);
        }
    }
}