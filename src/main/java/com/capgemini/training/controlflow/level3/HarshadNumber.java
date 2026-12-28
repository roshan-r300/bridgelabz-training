package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();
        int originalNumber = number;
        int sum = 0;

        if (number > 0) {

            while (originalNumber != 0) {
                int digit = originalNumber % 10;

                sum = sum + digit;

                originalNumber = originalNumber / 10;
            }

            if (number % sum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        } else {
            System.out.println("Enter a positive integer");
        }
    }
}