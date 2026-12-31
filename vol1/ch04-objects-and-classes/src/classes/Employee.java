package classes;

import java.time.LocalDate;

public class Employee {
    // EXERCISE 1: Add three private instance fields: String name, double salary, and java.time.LocalDate hireDay.
    // EXERCISE 2: Add a constructor Employee(String name, double salary, int year, int month, int day) that sets all fields (use LocalDate.of).
    // EXERCISE 3: Add getters getName(), getSalary(), getHireDay(). Do not add a setter for name or hireDay. Explain in a comment why.
    // EXERCISE 4: Add raiseSalary(double byPercent) that increases salary by that percentage.
    // EXERCISE 5: Add a second constructor Employee(String name) that calls this(name, 0, 2000, 1, 1).
    // EXERCISE 6: Override toString() to return something like Employee[name=Sam, salary=50000.0, hireDay=2020-03-15].
    // Write your code below this line.
    private String name;
    private double salary;
    private LocalDate hireDay;
}
