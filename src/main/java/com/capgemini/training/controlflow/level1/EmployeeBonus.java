package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double salary = scan.nextDouble();
        int years = scan.nextInt();

        double bonus = 0.0;

        if (years > 5) {
            bonus = salary * 5 / 100;
        }

        System.out.println("Bonus amount = " + bonus);
    }
}