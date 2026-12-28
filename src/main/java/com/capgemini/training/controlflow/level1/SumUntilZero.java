package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double total = 0.0;
        double number = scan.nextDouble();
		while (number != 0) {
            total = total + number;
            number = scan.nextDouble();
        }

        System.out.println("Total = " + total);
    }
}