package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class MultiplesFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		if (number > 0 && number < 100) {
            for (int i = 99; i >= 1; i--) {

                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Enter a positive integer below 100");
        }
    }
}