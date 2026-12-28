package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double kilometers = scan.nextDouble();
		double miles = kilometers * 0.621371;
		System.out.println("Miles = " + miles);
    }
}
