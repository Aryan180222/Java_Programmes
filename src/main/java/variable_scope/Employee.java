package variable_scope;

public class Employee {

    String name;
    int salary;

    static String company = "Google";
    static int count = 0;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {

        int bonus = 5000;

        System.out.println("Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("Salary: " + salary);
        System.out.println("Total Salary: " + (salary + bonus));
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Aryan", 50000);
        Employee e2 = new Employee("Aditya", 40000);

        e1.display();
        e2.display();

        System.out.println("Total Employees: " + count);
    }
}
