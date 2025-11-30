package Challenges;

import java.util.Scanner;

public class C06_Arithmetic {
    public static void main(String[] args) {
        /* Create a program that takes two numbers
        and
        shows results of all arithmetic operators (+, -, *, /, %).
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Arithmetic Calculator");
        System.out.print("Please enter your first number: ");
        int firstNum = sc.nextInt();
        System.out.print("Please enter your second number: ");
        int secondNum = sc.nextInt();

        System.out.println("Addition: " + (firstNum + secondNum));
        System.out.println("Subtraction: " + (firstNum - secondNum));
        System.out.println("Multiplication: " + (firstNum * secondNum));
        System.out.println("Division: " + (firstNum / secondNum));
        System.out.println("Modulo: " + (firstNum % secondNum));


    }
}
