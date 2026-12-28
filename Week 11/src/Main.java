import java.util.*;

interface Printable { void printDetails(); }
interface Payable { double calcPay(); }
interface Taxable extends Payable {
    double TAX_RATE = 0.10;
    double calcTax();
    default double netPay() { return calcPay() - calcTax(); }
}

class Person implements Printable {
    String name; int year_of_birth;
    Person(String n, int y) { name = n; year_of_birth = y; }
    public void printDetails() { System.out.println(name + " - Born: " + year_of_birth); }
}

class Student extends Person {
    String id; int sem;
    Student(String n, int y, String id, int sem) { super(n, y); this.id = id; this.sem = sem; }
    public void printDetails() { System.out.println("Student: " + name + ", ID: " + id + ", Sem: " + sem); }
}

abstract class Employee extends Person implements Taxable, Comparable<Employee> {
    String id; int joiningYear; String job;
    Employee(String n, int y, String id, int j, String job) { super(n, y); this.id = id; joiningYear = j; this.job = job; }
    int service() { return 2026 - joiningYear; }
    public double calcTax() { return TAX_RATE * calcPay(); }
    public abstract double calcPay();
    public int compareTo(Employee e) { return Double.compare(calcPay(), e.calcPay()); }
    public void printDetails() { System.out.println(name + " - " + job + " - Pay: " + calcPay()); }
}

class Administration extends Employee {
    Administration(String n, int y, String id, int j, String job) { super(n, y, id, j, job); }
    public double calcPay() { return 5000 * service(); }
}

class Faculty extends Employee {
    List<String> courses = new ArrayList<>();
    Faculty(String n, int y, String id, int j, String job) { super(n, y, id, j, job); }
    void setCourseList(List<String> c) { courses = c; }
    public double calcPay() { return 4000 * service(); }
    public void printDetails() { System.out.println("Faculty: " + name + " - Courses: " + courses + " - Pay: " + calcPay()); }
}

class Vendor implements Payable {
    String name; int units; double rate;
    Vendor(String n, int u, double r) { name = n; units = u; rate = r; }
    public double calcPay() { return units * rate; }
}

public class Main {
    public static void main(String[] args) {
        Faculty f1 = new Faculty("Ahmed", 1980, "E101", 2015, "Professor");
        Faculty f2 = new Faculty("Fatima", 1990, "E102", 2020, "Lecturer");
        f1.setCourseList(List.of("CS-201"));
        Administration a1 = new Administration("Kashif", 1985, "E001", 2010, "Clerk");
        Student s1 = new Student("Ali", 2004, "S101", 7);
        Student s2 = new Student("Ayesha", 2005, "S55", 5);
        Vendor v1 = new Vendor("Stationery", 100, 150);
        Vendor v2 = new Vendor("Tech", 50, 500);

        System.out.println("--- Payable ---");
        for (Payable p : new Payable[]{f1, f2, a1, v1, v2}) {
            System.out.println("Pay: " + p.calcPay());
            if (p instanceof Taxable t) System.out.println("Tax: " + t.calcTax() + ", Net: " + t.netPay());
        }

        System.out.println("--- Printable ---");
        for (Printable p : new Printable[]{s1, s2, f1, f2, a1}) p.printDetails();

        System.out.println("--- Sorted Descending ---");
        Employee[] e = {f1, f2, a1};
        Arrays.sort(e);
        for (int i = e.length - 1; i >= 0; i--) System.out.println(e[i].name + " - " + e[i].calcPay());
    }
}

