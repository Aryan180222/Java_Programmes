package Operators;

import java.util.Scanner;
public class RelationalOperators {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Equal: " + (a == b));
        System.out.println("Not Equal: " + (a != b));
        System.out.println("Greater: " + (a > b));
        System.out.println("Smaller: " + (a < b));
        System.out.println("Greater or Equal: " + (a >= b));
        System.out.println("Smaller or Equal: " + (a <= b));

        sc.close();

	}

}
