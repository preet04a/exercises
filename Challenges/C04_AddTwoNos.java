package Challenges;

import java.util.Scanner;

public class C04_AddTwoNos {
    public static void main(String[] args) {
        //Create a program to add two numbers.
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to our Calculator");
        System.out.print("Please enter the first number: ");
        int first = sc.nextInt();
        System.out.print("Please enter the second number: ");
        int second = sc.nextInt();
        int sum = first + second;
        System.out.println("Sum of two numbers: " + sum);
    }
}
