public class Main {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("Alice", 5000, 1000);
        BankAccount current = new CurrentAccount("Bob", 3000);

        System.out.println("=== Initial Account Details ===");
        savings.display();
        current.display();

        System.out.println("\n=== Testing Deposits ===");
        savings.deposit(500);
        current.deposit(1000);

        System.out.println("\n=== Testing Withdrawals ===");
        savings.withdraw(2000);
        savings.withdraw(3000);

        current.withdraw(1500);
        current.withdraw(5000);

        System.out.println("\n=== Final Account Details ===");
        savings.display();
        current.display();

        System.out.println("\n=== Demonstrating Encapsulation ===");
        System.out.println("Savings Holder: " + savings.getAccountHolder());
        System.out.println("Savings Balance: $" + savings.getBalance());
        System.out.println("Current Holder: " + current.getAccountHolder());
        System.out.println("Current Balance: $" + current.getBalance());
    }
}
