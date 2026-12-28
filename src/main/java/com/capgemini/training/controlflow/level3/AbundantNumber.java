package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();
        int sum = 0;

        if (number > 0) {

            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum = sum + i;
                }
            }

            if (sum > number) {
                System.out.println("Abundant Number");
            } else {
                System.out.println("Not an Abundant Number");
            }
        } else {
            System.out.println("Enter a positive integer");
        }
    }
}
