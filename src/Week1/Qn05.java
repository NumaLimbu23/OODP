package Week1;

import java.util.Scanner;

public class Qn05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of one side: ");
        double side = scanner.nextDouble();

        double area = side * side;
        System.out.println("Area of the square: " + area);

        scanner.close();
    }
}