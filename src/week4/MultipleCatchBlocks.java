package week4;

public class MultipleCatchBlocks {
    public static void main(String[] args) {
        try {
            String s = "123a";
            int n = Integer.parseInt(s);
            System.out.println(100 / n);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Division by zero: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        }
    }
}