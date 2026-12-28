package week4;

import java.io.IOException;

public class ThrowVsThrows {
    // 'throws': declares exception in method signature
    static void checkFile(String name) throws IOException {
        if (name == null || name.isEmpty()) {
            // 'throw': explicitly throws an exception object
            throw new IOException("Filename cannot be empty.");
        }
        System.out.println("File name is valid: " + name);
    }

    static void validateScore(int score) {
        if (score < 0) {
            throw new IllegalArgumentException("Score cannot be negative.");
        }
        System.out.println("Valid score: " + score);
    }

    public static void main(String[] args) {
        try {
            checkFile("");
        } catch (IOException e) {
            System.out.println("Caught from throws method: " + e.getMessage());
        }

        try {
            validateScore(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught from throw method: " + e.getMessage());
        }
    }
}