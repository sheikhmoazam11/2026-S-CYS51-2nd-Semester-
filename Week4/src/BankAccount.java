import java.util.Scanner;

class Account {
    String name;
    double balance;

    Account(String n, double b) {
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("New Balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance");
        } else {
            balance = balance - amount;
            System.out.println("New Balance: " + balance);
        }
    }

    void checkBalance() {
        System.out.println(name + " Balance: " + balance);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account ("Ali", 5000);

        System.out.println("1.Deposit 2.Withdraw 3.Check 4.Exit");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Amount: ");
                acc.deposit(sc.nextDouble());
                break;
            case 2:
                System.out.print("Amount: ");
                acc.withdraw(sc.nextDouble());
                break;
            case 3:
                acc.checkBalance();
                break;
            default:
                System.out.println("Exit");
        }
    }
}