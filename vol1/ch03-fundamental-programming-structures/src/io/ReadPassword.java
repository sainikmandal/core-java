package io;

import java.io.Console;
import java.util.Arrays;

public class ReadPassword {
    public static void main(String[] args) {
        Console console = System.console();

        if (console == null) {
            System.out.println("No console available. Run this from a real terminal, not an IDE.");
            return;
        }

        // EXERCISE: Read a username and a password using the Console above.
        // 1. Read the username with console.readLine("Username: ").
        // 2. Read the password with console.readPassword("Password: "). It returns a char[] and does not echo what you type.
        // 3. Compare the password with a secret of your choice using java.util.Arrays.equals(char[], char[]).
        // 4. Print "Access granted" or "Access denied".
        // 5. Overwrite the password array with java.util.Arrays.fill(password, ' ') once you are done with it.
        // Write your code below this line.

        String username = console.readLine("Username: ");
        if (username == null) {
            return;
        }

        char[] password = console.readPassword("Password: ");
        char[] secret = "sainik".toCharArray();
        boolean accessGranted = Arrays.equals(password, secret);
        if (password != null) {
            Arrays.fill(password, ' ');
        }
        System.out.println(accessGranted ? "Access granted" : "Access denied");
    }
}
