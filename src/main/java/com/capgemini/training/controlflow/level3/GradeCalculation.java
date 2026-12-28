package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class GradeCalculation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		double physics = scan.nextDouble();
        double chemistry = scan.nextDouble();
        double maths = scan.nextDouble();
		double average = (physics + chemistry + maths) / 3;
        double percentage = ((physics + chemistry + maths) / 300) * 100;

        System.out.println("Average Mark = " + average);
        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4, above agency-normalized standards");
        } else if (percentage >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3, at agency-normalized standards");
        } else if (percentage >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2, below, but approaching agency-normalized standards");
        } else if (percentage >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1, well below agency-normalized standards");
        } else if (percentage >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1-, too below agency-normalized standards");
        } else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }
    }
}