package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
        int power = scan.nextInt();
		long result = 1;
		if (number > 0 && power >= 0) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println("Result = " + result);
        } else {
            System.out.println("Invalid input");
        }
    }
}