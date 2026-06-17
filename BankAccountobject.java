class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}

class Demo {
    BankAccount createAccount() {
        BankAccount b = new BankAccount(12345, 50000);
        return b;
    }
}

public class BankAccountobject {
    public static void main(String[] args) {
        Demo d = new Demo();

        BankAccount acc = d.createAccount();

        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Balance: " + acc.balance);
    }
}
