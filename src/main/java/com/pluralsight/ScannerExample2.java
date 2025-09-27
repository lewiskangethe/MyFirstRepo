package com.pluralsight;

import java.util.Scanner;

public class ScannerExample2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        System.out.println("First Name: ");
//        String firstname = scanner.nextLine();
//        System.out.println("Hi " +firstname);
//
//
//        System.out.println("Age: ");
//        int age = scanner.nextInt();
//        System.out.println("Your age is: "+age);
//
//
//        System.out.println("Height in meters: ");
//        double height = scanner.nextDouble();
//        System.out.printf("Your height is: %.2f",height);
//        System.out.println(" ");
//
//
//        System.out.println("Do you like Java?(true or false) ");
//        boolean java = scanner.nextBoolean();
//        System.out.println("Do you like Java? " +java);
//
//        System.out.printf("Your name is: %s, Your age is: %d, Your height is: %.2f, Do you like Java? %b",firstname,age,height,java);
//
//        System.out.println("Enter the first number: ");
//        double first_number = scanner.nextDouble();
//        System.out.println("Enter the second number: ");
//        double second_number = scanner.nextDouble();
//        System.out.println("Possible calculations: (A)dd, (S)ubtract, (M)ultiply, (D)ivide");
//        System.out.println("Please select an option: ");
//        String operation = scanner.nextLine();



        //if statements
        System.out.println("Enter your age: ");
        int age2 = scanner.nextInt();
        if (age2 >= 18){
            System.out.println("You are an adult");}
        else if (age2 < 18) {
            System.out.println("You are not an adult yet");}

        System.out.println("Enter your grade A-F: ");
        String grade = scanner.nextLine();
        if (grade.equals "A"){
            System.out.println("Excellent");
        }
        else if (grade == "B") {
            System.out.println("Good job");
        }
        else if (grade == "C") {
            System.out.println("You passed");
        }
        else if (grade == "D") {
            System.out.println("Barely passed");
        }
        else if (grade == "F") {
            System.out.println("Failed");
        }


    }
}
