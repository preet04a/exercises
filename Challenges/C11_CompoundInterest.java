package Challenges;

import java.util.Scanner;

public class C11_CompoundInterest {
    public static void main(String[] args) {
        /* Create a program to calculate Compound Interest.
        CI = P (1 + R / 100) T (to the power of t)
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Compound Interest Calculator");
        System.out.print("Enter the principal amount (Rs): ");
        double p = sc.nextDouble();
        System.out.print("Enter the annual rate of interest (%): ");
        double r = sc.nextDouble();
        System.out.print("Enter the time period (in years): ");
        double t = sc.nextDouble();

        double compoundInterest = p * (Math.pow((1 + r / 100),t));
        System.out.println("Your Compound Interest is Rs. " + compoundInterest);
    }
}
