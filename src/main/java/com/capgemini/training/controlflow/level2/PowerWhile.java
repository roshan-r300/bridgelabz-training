package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();
        int power = scan.nextInt();

        long result = 1;
        int counter = 0;

        if (number > 0 && power >= 0) {
            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println("Result = " + result);
        } else {
            System.out.println("Invalid input");
        }
    }
}