package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SumUsingBreak {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double total = 0.0;
		while (true) {
            double number = scan.nextDouble();
				if (number <= 0) {
                break;
            }

            total = total + number;
        }

        System.out.println("Total = " + total);
    }
}