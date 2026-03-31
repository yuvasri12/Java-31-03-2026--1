//Bank Account System Program using java
// creating custom exception for insufficient balance
class InsufficientException extends Exception {
    public InsufficientException(String message) {
        super(message);
    }
}

// bank class
class BankAcc {
    private double balance = 0;

    // Constructor added
    public BankAcc(double initialBalance) {
        this.balance = initialBalance;
    }

    // deposit
    public void deposit(double amount) {
        this.balance += amount;  // Fixed: += instead of =
        System.out.println("amount deposited: " + amount);
    }

    // withdraw
    public void withdraw(double amount) throws InsufficientException {
        if (amount > balance) {
            throw new InsufficientException("not enough balance");
        }
        balance -= amount;
        System.out.println("Amount withdraw: " + amount);
    }

    // getter
    public double getBalance() {
        return balance;
    }
}

public class OOP2 {
    public static void main(String[] args) {
        BankAcc acc = new BankAcc(5000);

        try {
            acc.withdraw(2000);
            acc.withdraw(8000);  // This will throw exception
            System.out.println("final bal " + acc.getBalance());
        } catch (InsufficientException e) {
            System.out.println("Err: " + e.getMessage());
        }
    }
}
