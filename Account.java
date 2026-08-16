class Account {

    double balance;

    // No-argument constructor
    Account() {
        balance = 0;
    }

    // Parameterized constructor
    Account(double balance) {
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited: " + amount);
    }

    // Withdraw method
    void withdraw(double amount) {

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // Display balance
    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {

        // Using parameterized constructor
        Account a1 = new Account(5000);

        a1.displayBalance();

        a1.deposit(2000);

        a1.displayBalance();

        a1.withdraw(1000);

        a1.displayBalance();
    }
}