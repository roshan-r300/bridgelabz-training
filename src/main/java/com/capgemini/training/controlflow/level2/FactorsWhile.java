package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
        int counter = 1;
		if (number > 0) {
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }
        } else {
            System.out.println("Enter a positive integer");
        }
    }
}