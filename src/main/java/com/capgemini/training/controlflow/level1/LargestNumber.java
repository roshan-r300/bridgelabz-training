package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number1 = scan.nextInt();
        int number2 = scan.nextInt();
        int number3 = scan.nextInt();
		boolean first = number1 > number2 && number1 > number3;
        boolean second = number2 > number1 && number2 > number3;
        boolean third = number3 > number1 && number3 > number2;
		System.out.println("is the first number the largest? " + first);
        System.out.println("is the second number the largest? " + second);
        System.out.println("is the third number the largest? " + third);
    }
}