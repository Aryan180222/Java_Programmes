package Operators;

import java.util.Scanner;
public class LogicalOperators {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Age:");
		int age=sc.nextInt();
		
		System.out.print("Enter Marks:");
		int marks=sc.nextInt();
		
		boolean ageValid=age>=18;
		boolean marksValid=marks>=60;
		
        System.out.println("AND: " + (ageValid && marksValid));
        System.out.println("OR: " + (ageValid || marksValid));
        System.out.println("NOT: " + (!ageValid));

        if (ageValid && marksValid) {
            System.out.println("Eligible for admission");
        } else {
            System.out.println("Not eligible for admission");
        }

        sc.close();
	}
}