package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class BMICalculation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double weight = scan.nextDouble();
        double height = scan.nextDouble();
		if (weight > 0 && height > 0) {
			height = height / 100;

            double bmi = weight / (height * height);

            System.out.println("BMI = " + bmi);

            if (bmi < 18.5) {
                System.out.println("Underweight");
            } else if (bmi < 25) {
                System.out.println("Normal Weight");
            } else if (bmi < 30) {
                System.out.println("Overweight");
            } else {
                System.out.println("Obese");
            }
        } else {
            System.out.println("Invalid Input");
        }
    }
}