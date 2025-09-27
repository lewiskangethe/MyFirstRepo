package com.pluralsight;

import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("First Name: ");
        String firstname = scanner.nextLine();
        System.out.println("Hi " +firstname);

        System.out.println("Age: ");
        int age = scanner.nextInt();
        System.out.println("Your age is: "+age);
    }
}
