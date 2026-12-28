import java.util.ArrayList;
import java.util.List;
import java.time.Year;

class Person {
    protected String name;
    protected int year_of_birth;

    public Person(String name, int year_of_birth) {
        this.name = name;
        this.year_of_birth = year_of_birth;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Year of Birth: " + year_of_birth;
    }
}

class Student extends Person {
    private String studentID;
    private int enrolledSemester;

    public Student(String name, int year_of_birth, String studentID, int enrolledSemester) {
        super(name, year_of_birth);
        this.studentID = studentID;
        this.enrolledSemester = enrolledSemester;
    }

    public void display() {
        System.out.println("---- Student ----");
        System.out.println("Name: " + name + ", Year of Birth: " + year_of_birth);
        System.out.println("StudentID: " + studentID + ", Enrolled Semester: " + enrolledSemester);
    }

    @Override
    public String toString() {
        return super.toString() + ", StudentID: " + studentID + ", Enrolled Semester: " + enrolledSemester;
    }
}

abstract class Employee extends Person {
    protected String employeeID;
    protected int joiningYear;
    protected String jobTitle;

    public Employee(String name, int year_of_birth, String employeeID, int joiningYear, String jobTitle) {
        super(name, year_of_birth);
        this.employeeID = employeeID;
        this.joiningYear = joiningYear;
        this.jobTitle = jobTitle;
    }


    public abstract double CalcPay();

    public int getYearsOfService() {
        int currentYear = Year.now().getValue(); // 2026
        return currentYear - joiningYear;
    }

    @Override
    public String toString() {
        return super.toString() + ", EmployeeID: " + employeeID + ", Joining Year: " + joiningYear + ", Job Title: " + jobTitle + ", Pay: " + CalcPay();
    }
}

class Administration extends Employee {

    public Administration(String name, int year_of_birth, String employeeID, int joiningYear, String jobTitle) {
        super(name, year_of_birth, employeeID, joiningYear, jobTitle);
    }


    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }


    @Override
    public double CalcPay() {
        return 5000 * getYearsOfService();
    }

    @Override
    public String toString() {
        return "Administration - " + super.toString();
    }
}

class Faculty extends Employee {
    private List<String> List_of_CourseId;


    public Faculty(String name, int year_of_birth, String employeeID, int joiningYear, String jobTitle) {
        super(name, year_of_birth, employeeID, joiningYear, jobTitle);
        List_of_CourseId = new ArrayList<>();
    }

    public void setCourseList(List<String> courseList) {
        this.List_of_CourseId = courseList;
    }

    public List<String> getCourseList() {
        return List_of_CourseId;
    }


    @Override
    public double CalcPay() {
        return 4000 * getYearsOfService();
    }

    @Override
    public String toString() {
        return "Faculty - " + super.toString() + ", Courses: " + List_of_CourseId;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Ali", 2004, "2022-CS-101", 7);
        Student s2 = new Student("Ayesha", 2005, "2023-CS-55", 5);
        Student s3 = new Student("Bilal", 2003, "2021-EE-12", 9);


        Administration admin1 = new Administration("Sir Kashif", 1985, "EMP-001", 2010, "Clerk");
        admin1.setJobTitle("Senior Clerk"); // setJobTitle test
        System.out.println("Admin Job Title (getJobTitle): " + admin1.getJobTitle());


        Faculty f1 = new Faculty("Dr. Ahmed", 1980, "EMP-101", 2015, "Professor");
        Faculty f2 = new Faculty("Miss Fatima", 1990, "EMP-102", 2020, "Lecturer");


        f1.setCourseList(List.of("CS-201", "CS-301"));
        f2.setCourseList(List.of("CS-101", "MATH-101"));
        System.out.println("F1 Courses: " + f1.getCourseList());
        System.out.println("F2 Courses: " + f2.getCourseList());
        System.out.println();


        s1.display();
        s2.display();
        s3.display();
        System.out.println();


        System.out.println("---- Using Polymorphism - toString ----");
        Person[] people = {s1, s2, s3, admin1, f1, f2};
        for (Person p : people) {
            System.out.println(p.toString());
        }

        System.out.println();
        System.out.println("Admin Pay: " + admin1.CalcPay());
        System.out.println("Faculty1 Pay: " + f1.CalcPay());
        System.out.println("Faculty2 Pay: " + f2.CalcPay());
    }
}