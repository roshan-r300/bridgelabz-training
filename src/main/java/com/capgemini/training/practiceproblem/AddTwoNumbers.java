package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
        int b = scan.nextInt();
		int sum = a + b;
		System.out.println("Sum = " + sum);
    }
}
