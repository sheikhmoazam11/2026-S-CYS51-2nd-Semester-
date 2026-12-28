
class Person {
    protected String name;
    protected String address;

    public Person() {
        name = "Unknown";
        address = "Unknown";
    }

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void showPerson() {
        System.out.println("Name: " + name + ", Address: " + address);
    }
}

class Employee extends Person {
    protected int Emp_no;
    protected double pay;
    protected double house_rent;
    protected double medical_allow;

    public Employee() {
        super();
        Emp_no = 0;
        pay = 0;
        house_rent = 0;
        medical_allow = 0;
    }

    public Employee(String name, String address, int Emp_no, double pay, double house_rent, double medical_allow) {
        super(name, address);
        this.Emp_no = Emp_no;
        this.pay = pay;
        this.house_rent = house_rent;
        this.medical_allow = medical_allow;
    }

    public double calcSalary() {
        double total = pay + (house_rent / 100 * pay) + (medical_allow / 100 * pay);
        return total;
    }

    public void showEmployee() {
        showPerson();
        System.out.println("Emp No: " + Emp_no + ", Net Pay: " + pay + ", Salary: " + calcSalary());
    }
}

class Faculty extends Employee {
    protected String designation;
    protected String department;
    protected int years_of_education;

    public Faculty() {
        super();
        designation = "Unknown";
        department = "Unknown";
        years_of_education = 0;
    }

    public Faculty(String name, String address, int Emp_no, double pay, double house_rent, double medical_allow, String designation, String department, int years_of_education) {
        super(name, address, Emp_no, pay, house_rent, medical_allow);
        this.designation = designation;
        this.department = department;
        this.years_of_education = years_of_education;
    }

    @Override
    public double calcSalary() {
        double some_amount = 0;
        if (years_of_education == 16) {
            some_amount = 1500;
        } else if (years_of_education == 18) {
            some_amount = 2000;
        } else if (years_of_education > 18) {
            some_amount = 3000;
        }
        return pay + some_amount;
    }

    public void showFaculty() {
        showPerson();
        System.out.println("Emp No: " + Emp_no + ", Designation: " + designation + ", Dept: " + department + ", Education: " + years_of_education + " years");
        System.out.println("Net Pay: " + pay + ", Faculty Salary: " + calcSalary());
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Ali", "Lahore", 101, 50000, 10, 5);
        System.out.println("---- Employee ----");
        e1.showEmployee();

        System.out.println();

        Faculty f1 = new Faculty("Dr. Ahmed", "Lahore", 201, 80000, 10, 5, "Professor", "Computer Engg", 18);
        System.out.println("---- Faculty ----");
        f1.showFaculty();

        System.out.println();
        System.out.println("Faculty Salary by calcSalary(): " + f1.calcSalary());
    }
}