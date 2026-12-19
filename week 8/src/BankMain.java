import java.util.ArrayList;
import java.io.*;

class Person {
    String name, CNIC, phone;
    Person(String n, String c, String p) {
        name = n; CNIC = c; phone = p;
    }
    public String toString() {
        return name + " " + CNIC + " " + phone;
    }
}

class Account {
    String number;
    float amount;
    Client holder;
    static int count = 0;

    Account(float amt, Client h) {
        count++;
        number = "ACC" + count;
        amount = amt;
        holder = h;
    }

    float withdraw(float amt) {
        if (amt <= amount) amount = amount - amt;
        else System.out.println("Not enough balance");
        return amount;
    }

    float deposit(float amt) {
        amount = amount + amt;
        return amount;
    }

    public String toString() {
        return number + " Rs." + amount;
    }
}

class Client {
    String id;
    Person person;
    ArrayList<Account> list = new ArrayList<>();
    static int count = 0;

    Client(Person p) {
        count++;
        id = "C" + count;
        person = p;
    }

    float totalAmount() {
        float t = 0;
        for (Account a : list) t = t + a.amount;
        return t;
    }

    void addAccount(Account a) {
        list.add(a);
    }

    float withdraw(float amt, String no) {
        for (Account a : list)
            if (a.number.equals(no)) return a.withdraw(amt);
        return 0;
    }

    float deposit(float amt, String no) {
        for (Account a : list)
            if (a.number.equals(no)) return a.deposit(amt);
        return 0;
    }
}

class Bank {
    String name;
    ArrayList<Client> clients = new ArrayList<>();
    ArrayList<Account> accounts = new ArrayList<>();

    Bank(String n) { name = n; }

    Client addClient(Person p) {
        Client c = new Client(p);
        clients.add(c);
        return c;
    }

    Account addAccount(float amt, Client c) {
        Account a = new Account(amt, c);
        accounts.add(a);
        c.addAccount(a);
        return a;
    }

    Account searchAccount(String no) {
        for (Account a : accounts)
            if (a.number.equals(no)) return a;
        return null;
    }

    boolean removeClient(String id) {
        for (int i = 0; i < clients.size(); i++) {
            if (clients.get(i).id.equals(id)) {
                clients.remove(i);
                return true;
            }
        }
        return false;
    }

    float totalAmount() {
        float t = 0;
        for (Account a : accounts) t = t + a.amount;
        return t;
    }

    Client searchCustomer(String CNIC) {
        for (Client c : clients)
            if (c.person.CNIC.equals(CNIC)) return c;
        return null;
    }
}

public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank("HBL");

        // PART B - File se parhna
        try {
            BufferedReader br = new BufferedReader(new FileReader("clients.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                bank.addClient(new Person(p[0], p[1], p[2]));
            }
            br.close();
            System.out.println("File se load ho gaya!");
        } catch (Exception e) {
            System.out.println("File nahi mili");
            bank.addClient(new Person("Ali", "35202-1", "0300-1"));
            bank.addClient(new Person("Hasan", "35202-2", "0300-2"));
        }

        Client c1 = bank.clients.get(0);
        Client c2 = bank.clients.get(1);

        Account a1 = bank.addAccount(5000, c1);
        Account a2 = bank.addAccount(3000, c1);
        Account a3 = bank.addAccount(10000, c2);

        System.out.println("Ali Total: " + c1.totalAmount());
        System.out.println("Bank Total: " + bank.totalAmount());

        c1.deposit(1000, "ACC1");
        System.out.println("After Deposit: " + a1.amount);

        c1.withdraw(500, "ACC1");
        System.out.println("After Withdraw: " + a1.amount);

        System.out.println("Search CNIC: " + bank.searchCustomer("35202-1").person.name);
    }
}