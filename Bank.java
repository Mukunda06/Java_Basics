class Bank {
    final double INTEREST_RATE = 5.0;
    static double totalBankBalance = 0;
    String customerName;
    double balance;
    Bank(String name, double amount) {
        customerName = name;
        balance = amount;
        totalBankBalance += amount;
    }
    void deposit(double amount) {
        balance += amount;
        totalBankBalance += amount;
    }
    void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + INTEREST_RATE + "%");
    }
    static void showTotalBalance() {
        System.out.println("Total Bank Balance: " + totalBankBalance);
    }
    public static void main(String[] args) {
        Bank acc1 = new Bank("Reddy", 5000);
        Bank acc2 = new Bank("Anita", 8000);
        acc1.deposit(2000);
        acc1.display();
        acc2.display();
        Bank.showTotalBalance();
    }
}

