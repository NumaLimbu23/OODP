package week4;

// Checked: extends Exception
class MyCheckedException extends Exception {
    public MyCheckedException(String msg) {
        super(msg);
    }
}

// Unchecked: extends RuntimeException
class MyUncheckedException extends RuntimeException {
    public MyUncheckedException(String msg) {
        super(msg);
    }
}

public class CustomCheckedVsUnchecked {
    static void throwChecked() throws MyCheckedException {
        throw new MyCheckedException("This must be declared or caught.");
    }

    static void throwUnchecked() {
        throw new MyUncheckedException("No throws declaration required.");
    }

    public static void main(String[] args) {
        try {
            throwChecked();
        } catch (MyCheckedException e) {
            System.out.println("Checked caught: " + e.getMessage());
        }

        try {
            throwUnchecked();
        } catch (MyUncheckedException e) {
            System.out.println("Unchecked caught: " + e.getMessage());
        }
    }
}