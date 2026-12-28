package week4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class GracefulInputHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter a valid integer: ");
            try {
                number = sc.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter digits only.");
                sc.nextLine(); // Clear invalid input buffer
            }
        }

        System.out.println("Thank you! You entered: " + number);
        sc.close();
    }
}