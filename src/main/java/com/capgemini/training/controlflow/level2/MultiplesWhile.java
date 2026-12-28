package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class MultiplesWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
        int counter = 99;
		if (number > 0 && number < 100) {
            while (counter >= 1) {

                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                counter--;
            }
        } else {
            System.out.println("Enter a positive integer below 100");
        }
    }
}