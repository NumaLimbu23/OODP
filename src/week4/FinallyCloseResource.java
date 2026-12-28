package week4;

import java.io.FileReader;
import java.io.IOException;

public class FinallyCloseResource {
    public static void main(String[] args) {
        FileReader reader = null;
        try {
            reader = new FileReader("data.txt");
            System.out.println("File opened successfully. First char code: " + reader.read());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("File resource closed in finally.");
                } catch (IOException e) {
                    System.out.println("Failed to close file: " + e.getMessage());
                }
            }
        }
    }
}