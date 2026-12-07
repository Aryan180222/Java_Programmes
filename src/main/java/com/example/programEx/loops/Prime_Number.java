package com.example.programEx.loops;

import java.util.Scanner;

public class Prime_Number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        boolean isPrime = num > 1;

        for (int i = 2; i <= num / i && isPrime; i++) {

            if (num % i == 0) {
                isPrime = false;
            }
        }

        if (isPrime) {
            System.out.println(num + " is Prime");
        } else {
            System.out.println(num + " is Not Prime");
        }

        sc.close();
    }
}
