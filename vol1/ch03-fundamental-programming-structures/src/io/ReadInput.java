package io;

import java.util.Scanner;

public class ReadInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // EXERCISE: Read from System.in using the Scanner above.
        // 1. Ask the user for their name with System.out.print, then read it with in.nextLine().
        // 2. Ask for their age and read it with in.nextInt().
        // 3. Print: Hello <name>, next year you will be <age + 1>.
        // Write your code below this line.
        System.out.print("What is your name? ");
        String name = in.nextLine().stripTrailing();
        System.out.print("Write your age: ");
        int age = in.nextInt();

        String greeting = "Hello " + name + ", next year you will be " + (age + 1) + ".";
        System.out.println(greeting);

        in.close();
    }
}
