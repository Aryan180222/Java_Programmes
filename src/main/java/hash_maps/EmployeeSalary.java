package hash_maps;

import java.util.Scanner;
import java.util.HashMap;

public class EmployeeSalary {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Double> employees = new HashMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter employee name: ");
            String name = sc.next();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();

            employees.put(name, salary);
        }

        System.out.println("Employee Details:");

        for (String name : employees.keySet()) {
            System.out.println(name + " : " + employees.get(name));
        }

        System.out.print("Enter employee name to search: ");
        String search = sc.next();

        if (employees.containsKey(search)) {
            System.out.println("Salary: " + employees.get(search));
        } 
        else {
            System.out.println("Employee not found");
        }

        sc.close();

	}

}
