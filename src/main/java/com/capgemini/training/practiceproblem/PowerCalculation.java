package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class PowerCalculation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double base = scan.nextDouble();
        double exponent = scan.nextDouble();
		double result = Math.pow(base, exponent);
		System.out.println("Result = " + result);
    }
}
