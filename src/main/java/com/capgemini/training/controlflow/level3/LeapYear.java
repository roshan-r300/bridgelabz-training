package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int year = scan.nextInt();
		
		if (year < 1582) {
            System.out.println("Invalid Year");
        } else if (year % 400 == 0) {
            System.out.println("The Year is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println("The Year is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println("The Year is a Leap Year");
        } else {
            System.out.println("The Year is not a Leap Year");
        }
    }
}