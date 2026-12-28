package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

class CelsiusToFahrenheit {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
		double celsius = input.nextDouble();
		double fahrenheitResult = (celsius * 9 / 5) + 32;
		System.out.println("The " + celsius
        + " celsius is " + fahrenheitResult + " fahrenheit");
    }
}