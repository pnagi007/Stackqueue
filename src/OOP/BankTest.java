package OOP;
public class BankTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1234567890", 500.0);
        account.deposit(200.0);
        account.withdraw(100.0);
        System.out.println("Current Balance: " + account.getBalance());
        account.withdraw(1000.0);
        account.deposit(-50.0);
    }
}
class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance can't be negative. Setting to 0.");
        }
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Withdraw amount must be positive.");
        }
    }
    public double getBalance() {
        return balance;
    }
}
