package week4;

public class ReliabilityAndFlowControl {
    public static void main(String[] args) {
        int[] numerators = {100, 50, 80, 40};
        int[] denominators = {10, 0, 4, 2};

        for (int i = 0; i < numerators.length; i++) {
            try {
                int result = numerators[i] / denominators[i];
                System.out.println("Step " + (i + 1) + ": " + result);
            } catch (ArithmeticException e) {
                System.out.println("Step " + (i + 1) + ": Skipped (cannot divide by zero).");
            }
        }

        System.out.println("All records processed reliably!");
    }
}