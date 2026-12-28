package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

class TriangleArea {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
		double base = input.nextDouble();
        double height = input.nextDouble();
		double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54);
		System.out.println("The area of the triangle in square centimeters is "
        + areaCm + " and square inches is " + areaInches);
    }
}