package Challenges;

import java.util.Scanner;

public class C05_SwapTwoNos {
    public static void main(String[] args) {
        //Create a program to swap two numbers
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Swapping Station");
        System.out.print("Enter value of A: ");
        int a = sc.nextInt();
        System.out.print("Enter value of B: ");
        int b = sc.nextInt();

        int c = a;
        a = b;
        b = c;
        System.out.println("Swapping done!");
        System.out.println("Value of A = " + a);
        System.out.println("Value of B = " + b);
    }
}
