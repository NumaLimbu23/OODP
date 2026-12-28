package week4;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String msg) {
        super(msg);
    }
}

public class MultipleCustomExceptions {
    static double balance = 500.0;

    static void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance! Available: $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrew $" + amount + ". Remaining balance: $" + balance);
    }

    public static void main(String[] args) {
        double[] requests = {-50, 700, 200};
        for (double amt : requests) {
            try {
                withdraw(amt);
            } catch (InvalidAmountException | InsufficientFundsException e) {
                System.out.println("Transaction failed: " + e.getMessage());
            }
        }
    }
}