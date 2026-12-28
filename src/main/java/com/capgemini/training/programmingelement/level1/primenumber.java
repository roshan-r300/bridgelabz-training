package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class primenumber {
    public static void main(String args[]) {

        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        if (num <= 1) {
            System.out.println("Not a prime");
        }
        else if (num == 2 || num == 3 || num == 5 || num == 7) {
            System.out.println("Prime");
        }
        else if (num % 2 == 0 || num % 3 == 0 || num % 5 == 0 || num % 7 == 0) {
            System.out.println("Not a prime");
        }
        else {
            System.out.println("Prime");
        }

        scan.close();
    }
}