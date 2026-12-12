public class AtmMachine {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.deposit(1200);
        account.withdraw(600);
        System.out.println("Available balance is " + account.getBalance());
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid or insufficient funds");
        }
    }

    public double getBalance() {
        return balance;
    }
}