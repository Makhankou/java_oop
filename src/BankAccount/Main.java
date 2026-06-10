package BankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount1 = new BankAccount("Jane Doe", 1000);
        bankAccount1.withdraw(100);
        System.out.println(bankAccount1.getBalance());
    }
}
