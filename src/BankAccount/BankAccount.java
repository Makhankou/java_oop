package BankAccount;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void withdraw(double withdraw) {
        balance -= withdraw;
    }

    public void deposit(double deposit) {
        balance += deposit;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

}
