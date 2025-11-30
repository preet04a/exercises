package Challenges;

import java.util.Scanner;

public class C07_FloatMultiplication {
    public static void main(String[] args) {
        //Create a program to calculate product of two floating points numbers

        Scanner sc = new Scanner(System.in);
        System.out.println("We are doing Float Multiplication");
        System.out.print("Please enter first decimal number: ");
        double firstNum = sc.nextDouble();
        System.out.print("Please enter second decimal number: ");
        double secondNum = sc.nextDouble();

        double product = firstNum * secondNum;

        System.out.println("Product of two floating points numbers is: " + product);
    }
}
