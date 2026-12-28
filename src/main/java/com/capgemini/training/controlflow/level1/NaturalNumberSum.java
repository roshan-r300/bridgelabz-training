package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NaturalNumberSum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		if (number > 0) {
            long sum = (long) number * (number + 1L) / 2;
			System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
    }
}