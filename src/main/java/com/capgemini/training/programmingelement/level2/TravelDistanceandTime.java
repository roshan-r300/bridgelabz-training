package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

class TravelDetails {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
		String name = input.nextLine();
        String fromCity = input.nextLine();
        String viaCity = input.nextLine();
        String toCity = input.nextLine();
		double fromToVia = input.nextDouble();
        double viaToFinalCity = input.nextDouble();
		double time1 = input.nextDouble();
        double time2 = input.nextDouble();
		double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = time1 + time2;
		System.out.println(name + " travels from " + fromCity
        + " to " + toCity + " via " + viaCity
        + ". Total distance is " + totalDistance
        + " miles and total time is " + totalTime + " hours");
    }
}