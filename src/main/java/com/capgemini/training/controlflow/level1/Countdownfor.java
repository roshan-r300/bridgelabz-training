package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class CountdownFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int counter = scan.nextInt();
		for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }
    }
}