package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
        int greatestFactor = 1;
        int counter = number - 1;
		if (number > 1) {
            while (counter >= 1) {

                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
            }

            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1");
        }
    }
}