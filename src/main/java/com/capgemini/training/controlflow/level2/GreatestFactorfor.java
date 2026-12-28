package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
        int greatestFactor = 1;
		if (number > 1) {
            for (int i = number - 1; i >= 1; i--) {

                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1");
        }
    }
}