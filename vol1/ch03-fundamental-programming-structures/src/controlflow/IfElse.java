package controlflow;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your marks (0-100): ");
        int marks = in.nextInt();
        in.close();

        // EXERCISE: Use a switch with guarded cases on the marks value read above.
        // 1. If marks is below 0 or above 100, print "Invalid marks" and stop (hint: use return).
        // 2. Otherwise print the grade:
        //      90 and above -> A
        //      75 to 89     -> B
        //      50 to 74     -> C
        //      below 50     -> F
        // 3. After the grade, print "Pass" if marks are 50 or more, otherwise "Fail".
        // 4. Test with: -5, 101, 0, 49, 50, 74, 75, 89, 90, 100.
        // Write your code below this line.
        switch (Integer.valueOf(marks)) {
            case Integer score when score < 0 || score > 100 -> {
                System.out.println("Invalid marks");
                return;
            }
            case Integer score when score >= 90 -> System.out.println("A");
            case Integer score when score >= 75 -> System.out.println("B");
            case Integer score when score >= 50 -> System.out.println("C");
            default -> System.out.println("F");
        }

        if (marks >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
