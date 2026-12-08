package oop;

class Person {
    protected String firstName, lastName;
    protected int age;
    public Person(String fn, String ln, int age) {
        this.firstName = fn;
        this.lastName = ln;
        this.age = age;
    }
    public void greet() {
        System.out.println("Hello, I am " + firstName + " " + lastName + "," + age + " years old.....");
    }
}

class Employee2 extends Person {
    protected String employeeId, dept;
    public Employee2(String fn, String ln, int age, String id, String dept) {
        super(fn, ln, age);
        this.employeeId = id;
        this.dept = dept;
    }
    @Override 
    public void greet() {
        super.greet();
        System.out.println("I work as " + employeeId + " in " + dept + " department");
    }
}

class Professor extends Employee2 {
    private String subject;
    public Professor(String fn, String ln, int age, String id, String dept, String subject) {
        super(fn, ln, age, id, dept);
        this.subject = subject;
    }
    public void teach() {
        System.out.printf("%s %s is teaching %s.%n", firstName, lastName, subject);
    }
}

class AdminStaff extends Employee2 {
    private String role;
    public AdminStaff(String fn, String ln, int age,
                      String id, String dept, String role) {
        super(fn, ln, age, id, dept);
        this.role = role;
    }
    public void support() {
        System.out.println(firstName + " " + lastName + " is performing administrative role:" + role);
    }
}

interface Trainable {
    void conductTraining(String topic);
}

interface Payable {
    double computeMonthlyPay(double baseSalary);
}

class HeadOfDepartment extends Professor implements Trainable, Payable {
    private String hoDName;
    public HeadOfDepartment(String fn, String ln, int age, String id, String dept, String subject, String hoDName) {
        super(fn, ln, age, id, dept, subject);
        this.hoDName = hoDName;
    }
    public void meetFaculty() {
        System.out.println("HoD " + hoDName + " is meeting faculty of " + dept);
    }
    @Override
    public void conductTraining(String topic) {
        System.out.println("HoD " + hoDName + " is conducting training on " + topic);
    }
    @Override
    public double computeMonthlyPay(double baseSalary) {
        double bonus = 0.10 * baseSalary;
        return baseSalary + bonus;
    }
}

public class Inheritance {
    public static void main(String[] args) {
        System.out.println("*** Single inheritance demo ***");
        Employee2 emp = new Employee2("John", "Doe", 30, "E123", "Admin");
        emp.greet();

        System.out.println("\n*** Multilevel inheritance demo ***");
        Professor prof = new Professor("Alice", "Green", 45, "P456", "Computer Science", "OOP");
        prof.greet();
        prof.teach();

        System.out.println("\n*** Hierarchical inheritance demo ***");
        AdminStaff as = new AdminStaff("Carlos", "Roy", 40, "A789", "Finance", "Payroll");
        as.greet();
        as.support();

        System.out.println("\n*** Hybrid inheritance (via interfaces) demo ***");
        HeadOfDepartment hod = new HeadOfDepartment("Dr.", "Xavier", 55, "H010", "Physics", "Quantum Mechanics", "Dr. Xavier");

        hod.greet();
        hod.teach();
        hod.meetFaculty();
        hod.conductTraining("Leadership");
        double totalPay = hod.computeMonthlyPay(150_000);
        System.out.println("HoD total pay = Rs" + totalPay + " per month");
    }
}
