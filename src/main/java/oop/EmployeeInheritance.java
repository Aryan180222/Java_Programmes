package oop;


class Employee {

    int id;
    String name;
    double salary;

    // Parent class constructor
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child class
class Manager extends Employee {

    String department;

    Manager(int id, String name, double salary,
            String department) {

        super(id, name, salary);
        this.department = department;
    }

    // Method overriding
    @Override
    void display() {
        super.display();
        System.out.println("Department: " + department);
    }
}

// Another child class
class Developer extends Employee {

    String programmingLanguage;

    Developer(int id, String name, double salary,
              String programmingLanguage) {

        super(id, name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    void display() {
        super.display();
        System.out.println(
            "Programming Language: " + programmingLanguage
        );
    }
}

public class EmployeeInheritance {

    public static void main(String[] args) {

        Employee e1 =
            new Manager(101, "Rahul", 60000, "IT");

        Employee e2 =
            new Developer(102, "Amit", 50000, "Java");

        System.out.println("Manager Details:");
        e1.display();

        System.out.println("\nDeveloper Details:");
        e2.display();
    }
}
