package week4;

import java.io.IOException;

public class ExceptionPropagation {
    static void methodC() throws IOException {
        throw new IOException("Error originated in methodC");
    }

    static void methodB() throws IOException {
        methodC();
    }

    static void methodA() throws IOException {
        methodB();
    }

    public static void main(String[] args) {
        try {
            methodA();
        } catch (IOException e) {
            System.out.println("Caught in main(): " + e.getMessage());
        }
    }
}