package com.pluralsight;

public class StringFormat {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 25;
        double gpa = 3.6789;
        String first_variable = String.format("Name: %s",name);
        String second_variable = String.format("Age: %d", age);
        String third_variable = String.format("GPA: %.4f", gpa);
        System.out.println(first_variable);
        System.out.println(second_variable);
        System.out.println(third_variable);

        String message1 = String.format("Name: %s, Age: %d, GPA: %.4f", name,age,gpa);
        System.out.println(message1);
        System.out.printf("Name: %s, Age: %d, GPA: %.4f",name, age, gpa);
    }
}
