package Challenges;

import java.util.Scanner;

public class C10_SimpleInterest {
    public static void main(String[] args) {
        /* Create a program to calculate simple interest.
        Simple Interest = (P * R * T) / 100
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Simple Interest Calculator");
        System.out.print("Enter the principal amount (Rs): ");
        double p = sc.nextDouble();
        System.out.print("Enter the annual rate of interest (%): ");
        double r = sc.nextDouble();
        System.out.print("Enter the time period (in years): ");
        double t = sc.nextDouble();

        double simpleInterest = (p * r * t) / 100;
        System.out.println("Your Simple Interest is Rs. " + simpleInterest);
    }
}
