package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class CountdownWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int counter = scan.nextInt();
		while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
    }
}