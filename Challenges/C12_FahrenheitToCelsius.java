package Challenges;

import java.util.Scanner;

public class C12_FahrenheitToCelsius {
    public static void main(String[] args) {
        /* Create a program to convert Fahrenheit to Celsius.
        C = (F - 32) * 5 / 9.
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Fahrenheit to Celsius Converter ===");
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.printf("%.2f°F is equal to %.2f°C", fahrenheit, celsius);
    }
}
