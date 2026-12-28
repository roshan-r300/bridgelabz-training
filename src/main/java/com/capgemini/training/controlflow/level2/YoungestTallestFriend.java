package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		System.out.println("Enter Amar's age and height:");
        int amarAge = scan.nextInt();
        double amarHeight = scan.nextDouble();
		System.out.println("Enter Akbar's age and height:");
        int akbarAge = scan.nextInt();
        double akbarHeight = scan.nextDouble();
		System.out.println("Enter Anthony's age and height:");
        int anthonyAge = scan.nextInt();
        double anthonyHeight = scan.nextDouble();

        // Find the youngest friend
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest friend is Amar");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest friend is Akbar");
        } else {
            System.out.println("Youngest friend is Anthony");
        }

        // Find the tallest friend
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest friend is Amar");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest friend is Akbar");
        } else {
            System.out.println("Tallest friend is Anthony");
        }
    }
}