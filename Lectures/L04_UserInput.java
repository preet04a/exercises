package Lectures;

import java.util.Scanner;

public class L04_UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = sc.nextLine();
        System.out.println("Good Morning " + name);
        System.out.print(name + ", also tell me your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: " + age);
    }
}
