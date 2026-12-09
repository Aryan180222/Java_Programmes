package variable_scope;

import java.util.Scanner;

public class VariableScope {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            int square = num * num;
            System.out.println("Square: " + square);
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("Iteration: " + i);
        }

        System.out.println("Number: " + num);

        sc.close();
    }
}
