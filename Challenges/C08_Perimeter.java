package Challenges;

import java.util.Scanner;

public class C08_Perimeter {
    public static void main(String[] args) {
        /* Create a program to calculate the Perimeter of a rectangle.
        Perimeter of rectangle ABCD = A + B + C + D.
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Perimeter of a Rectangle");
        System.out.print("Enter the value of A: ");
        double a = sc.nextDouble();
        System.out.print("Enter the value of B: ");
        double b = sc.nextDouble();
        System.out.print("Enter the value of C: ");
        double c = sc.nextDouble();
        System.out.print("Enter the value of D: ");
        double d = sc.nextDouble();

        double perimeter = a + b + c + d;
        System.out.println("Perimeter of a rectangle is: " + perimeter + "cm");
    }
}
