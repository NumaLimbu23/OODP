package week4;

public class MultipleExceptionsSingleTry {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        String text = null;

        try {
            int choice = 2;
            if (choice == 1) {
                int x = 10 / 0;
            } else if (choice == 2) {
                System.out.println(numbers[5]);
            } else if (choice == 3) {
                System.out.println(text.length());
            }
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Null pointer error: " + e.getMessage());
        }
    }
}