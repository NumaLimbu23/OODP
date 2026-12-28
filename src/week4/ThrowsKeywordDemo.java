package week4;

import java.io.IOException;

public class ThrowsKeywordDemo {
    static void readConfig() throws IOException {
        throw new IOException("Configuration file is missing.");
    }

    public static void main(String[] args) {
        try {
            readConfig();
        } catch (IOException e) {
            System.out.println("Handled in main(): " + e.getMessage());
        }
    }
}