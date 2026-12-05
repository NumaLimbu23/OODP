package Week1;

import java.util.Scanner;

public class Qn10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter quantity of items: ");
        int quantity = scanner.nextInt();

        System.out.print("Enter price per item: ");
        double price = scanner.nextDouble();

        double totalCost = quantity * price;
        System.out.println("Total cost: " + totalCost);

        scanner.close();
    }
}