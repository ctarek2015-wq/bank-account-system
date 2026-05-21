public class SavingsAccount extends BankAccount {
    private double minimumBalance;

    public SavingsAccount(String accountHolder, double balance, double minimumBalance) {
        super(accountHolder, balance);
        this.minimumBalance = minimumBalance;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Must be positive.");
        } else if (getBalance() - amount < minimumBalance) {
            System.out.println("Withdrawal denied. Minimum balance of $" + minimumBalance + " must be maintained.");
        } else {
            System.out.println("Withdrew: $" + amount);
            setBalance(getBalance() - amount);
        }
    }

    @Override
    public void display() {
        System.out.println("Savings Account - Holder: " + getAccountHolder() + ", Balance: $" + getBalance() + ", Minimum Balance: $" + minimumBalance);
    }
}
