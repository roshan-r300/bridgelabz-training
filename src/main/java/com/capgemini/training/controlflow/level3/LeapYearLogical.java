package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int year = scan.nextInt();
		if (year >= 1582 && 
            ((year % 4 == 0 && year % 100 != 0) || 
             year % 400 == 0)) {

            System.out.println("The Year is a Leap Year");
        } else {
            System.out.println("Not a Leap Year or Invalid Year");
        }
    }
}