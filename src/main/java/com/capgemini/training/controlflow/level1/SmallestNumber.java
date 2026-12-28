package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SmallestNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number1 = scan.nextInt();
        int number2 = scan.nextInt();
        int number3 = scan.nextInt();
		boolean result = number1 < number2 && number1 < number3;
		System.out.println("Is the first number the smallest? " + result);
    }
}