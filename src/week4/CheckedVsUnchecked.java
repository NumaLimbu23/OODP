package week4;

import java.io.FileReader;
import java.io.IOException;

public class CheckedVsUnchecked {
    public static void main(String[] args) {
        // Checked: compiler forces handling
        try {
            FileReader fr = new FileReader("nonexistent.txt");
            fr.close();
        } catch (IOException e) {
            System.out.println("Checked Exception handled: " + e.getClass().getSimpleName());
        }

        // Unchecked: handling is optional at compile time
        try {
            int num = Integer.parseInt("abc");
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Unchecked Exception handled: " + e.getClass().getSimpleName());
        }
    }
}