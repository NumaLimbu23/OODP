package week4;

import java.util.Scanner;

public class ThrowKeywordDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter percentage (0-100): ");
        int marks = sc.nextInt();
        sc.close();

        try {
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            }
            System.out.println("Valid marks: " + marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Manually thrown exception caught: " + e.getMessage());
        }
    }
}