package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();
		if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;
            long i = 1;
		while (i <= number) {
                loopSum = loopSum + i;
                i++;
            }
			System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using while loop = " + loopSum);
            System.out.println("Both results are equal: " + (formulaSum == loopSum));

        } else {
            System.out.println("Not a natural number");
        }
    }
}