package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();

        if (number >= 0 && number <= 20) {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Enter a number between 0 and 20");
        }
    }
}