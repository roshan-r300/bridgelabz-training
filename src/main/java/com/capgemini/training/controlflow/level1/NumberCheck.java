package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NumberCheck {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
}