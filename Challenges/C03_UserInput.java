package Challenges;

import java.util.Scanner;

public class C03_UserInput {
    public static void main(String[] args) {
        /*Create a program to input name of the person
        and respond with "Welcome NAME to KG Coding".
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = sc.nextLine();
        System.out.println("Welcome " + name + " to KG Coding");
    }
}
