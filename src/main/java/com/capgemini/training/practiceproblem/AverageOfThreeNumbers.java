package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();
		double average = (a + b + c) / 3;
		System.out.println("Average = " + average);
    }
}
