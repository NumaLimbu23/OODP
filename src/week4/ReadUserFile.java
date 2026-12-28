package week4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadUserFile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter filename to read: ");
        String filename = input.nextLine();

        try (Scanner fileScanner = new Scanner(new File(filename))) {
            System.out.println("--- File Content ---");
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' was not found.");
        } finally {
            input.close();
        }
    }
}