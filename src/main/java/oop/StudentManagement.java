package oop;

import java.util.Scanner;
import java.util.ArrayList;

class Student{
	private int rollNo;
	private String name;
	private double marks;
	
	Student(int rollNo, String name, double marks){
		this.rollNo=rollNo;
		this.name=name;
		this.marks=marks;
	}
	
	void display() {
		System.out.println("Roll No:" + rollNo);
		System.out.println("Name:" + name);
		System.out.println("Marks:" + marks);
	}
	
	int getRollno() {
		return rollNo;
	}
	
}

public class StudentManagement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Student> students=new ArrayList<>();
		
		while (true) {
			System.out.println("1. Add Student");
			System.out.println("2. Display Student");
			System.out.println("3. Search Student");
			System.out.println("4. Exit");
			
			System.out.print("Enter Choice:");
			int choice=sc.nextInt();
			
			switch(choice) {
			
				case 1:
					System.out.print("Enter Roll No: ");
	            	int roll = sc.nextInt();
	
	            	sc.nextLine();
	
		            System.out.print("Enter Name: ");
		            String name = sc.nextLine();
		
		            System.out.print("Enter Marks: ");
		            double marks = sc.nextDouble();
		
		            students.add(new Student(roll, name, marks));
		
		            System.out.println("Student Added Successfully!");
		            break;
	
				case 2:
		            if (students.isEmpty()) {
		                System.out.println("No students found.");
		            } else {
		                for (Student s : students) {
		                    s.display();
		                }
		            }
		            break;
	
				case 3:
		            System.out.print("Enter Roll No to search: ");
		            int searchRoll = sc.nextInt();
		
		            boolean found = false;
		
		            for (Student s : students) {
		                if (s.getRollno() == searchRoll) {
		                    s.display();
		                    found = true;
		                    break;
		                }
		            }
		
		            if (!found) {
		                System.out.println("Student Not Found!");
		            }
		            break;
	
				case 4:
		            System.out.println("Exiting...");
		            sc.close();
	            return;
	
				default:
					System.out.println("Invalid Choice!");
			}
		}
	}
}
