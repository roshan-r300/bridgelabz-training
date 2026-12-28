package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double radius = scan.nextDouble();
		double area = Math.PI * radius * radius;
		System.out.println("Area of circle = " + area);
    }
}
