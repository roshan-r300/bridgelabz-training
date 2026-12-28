package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		if (number >= 0 && number <= 20) {
            long factorial = 1;
            int i = 1;
			while (i <= number) {
                factorial = factorial * i;
                i++;
            }

            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Enter a number between 0 and 20");
        }
    }
}