package Challenges;

import java.util.Scanner;

public class C09_TriangleArea {
    public static void main(String[] args) {
       /* Create a program to calculate the Area of a Triangle
        Area of a triangle = 1/2 * B * H.
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Area calculator");
        System.out.print("Please enter your base in cms: ");
        double base = sc.nextDouble();
        System.out.print("Now, enter your perpendicular height in cms: ");
        double height = sc.nextDouble();

        double area = (0.5 * base * height); // double area = (base * height) / 2;
        System.out.println("Area of a Triangle: " + area + "cms");

    }
}
