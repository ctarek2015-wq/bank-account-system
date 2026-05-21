public class CurrentAccount extends BankAccount {

    public CurrentAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Must be positive.");
        } else if (amount > getBalance()) {
            System.out.println("Withdrawal denied. Insufficient funds.");
        } else {
            System.out.println("Withdrew: $" + amount);
            setBalance(getBalance() - amount);
        }
    }

    @Override
    public void display() {
        System.out.println("Current Account - Holder: " + getAccountHolder() + ", Balance: $" + getBalance());
    }
}
