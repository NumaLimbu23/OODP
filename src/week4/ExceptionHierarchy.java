package week4;

import java.io.FileReader;
import java.io.IOException;

/*
 * Java Throwable Hierarchy:
 *
 * java.lang.Object
 *  └── java.lang.Throwable
 *       ├── java.lang.Error (Unchecked)
 *       │    ├── VirtualMachineError (OutOfMemoryError, StackOverflowError)
 *       │    └── AssertionError
 *       └── java.lang.Exception
 *            ├── Checked Exceptions (Compile-time)
 *            │    ├── IOException (FileNotFoundException, EOFException)
 *            │    ├── SQLException
 *            │    └── ClassNotFoundException
 *            └── RuntimeException (Unchecked - Runtime)
 *                 ├── ArithmeticException
 *                 ├── NullPointerException
 *                 ├── ArrayIndexOutOfBoundsException
 *                 ├── NumberFormatException
 *                 └── IllegalArgumentException
 */
public class ExceptionHierarchy {
    public static void main(String[] args) {
        try {
            int[] arr = new int[3];
            System.out.println(arr[5]);
        } catch (RuntimeException e) {
            System.out.println("RuntimeException (Unchecked): " + e);
        }

        try {
            new FileReader("missing.txt");
        } catch (IOException e) {
            System.out.println("IOException (Checked): " + e);
        }
    }
}