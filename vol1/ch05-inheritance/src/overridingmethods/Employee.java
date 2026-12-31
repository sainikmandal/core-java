package overridingmethods;

public class Employee {
    private final String name;
    private final double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // EXERCISE 1: Add a public getRole() method that returns "Employee".
    // Write your code below this line.
    public String getRole() {
      return "Employee";
    }
}
