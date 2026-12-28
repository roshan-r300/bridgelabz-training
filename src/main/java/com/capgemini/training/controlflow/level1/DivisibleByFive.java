package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		boolean result = number % 5 == 0;
		System.out.println("Is the number " + number + " divisible by 5? " + result);
    }
}