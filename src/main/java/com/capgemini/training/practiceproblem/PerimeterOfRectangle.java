package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double length = scan.nextDouble();
        double width = scan.nextDouble();
		double perimeter = 2 * (length + width);
		System.out.println("Perimeter = " + perimeter);
    }
}
