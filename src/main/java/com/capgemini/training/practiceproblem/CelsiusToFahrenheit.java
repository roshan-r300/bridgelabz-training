package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double celsius = scan.nextDouble();
		double fahrenheit = (celsius * 9 / 5) + 32;
		System.out.println("Fahrenheit = " + fahrenheit);
    }
}
