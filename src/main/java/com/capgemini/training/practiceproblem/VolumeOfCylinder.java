package com.capgemini.training.practiceproblem;
import java.util.Scanner;

public class VolumeOfCylinder {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double radius = scan.nextDouble();
        double height = scan.nextDouble();
		double volume = Math.PI * radius * radius * height;
		System.out.println("Volume of cylinder = " + volume);
    }
}
