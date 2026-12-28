package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double principal = scan.nextDouble();
        double rate = scan.nextDouble();
        double time = scan.nextDouble();
		double interest = (principal * rate * time) / 100;
		System.out.println("Simple Interest = " + interest);
    }
}
