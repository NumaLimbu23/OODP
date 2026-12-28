package week4;

import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class NegativeNumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        try {
            int num = sc.nextInt();
            if (num < 0) {
                throw new NegativeNumberException("Negative numbers are not allowed: " + num);
            }
            System.out.println("You entered: " + num);
        } catch (NegativeNumberException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}