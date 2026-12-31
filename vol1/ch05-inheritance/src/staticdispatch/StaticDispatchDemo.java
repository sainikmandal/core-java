package staticdispatch;

public class StaticDispatchDemo {
    private static class Employee {
    }

    private static class Manager extends Employee {
    }

    private static String describe(Employee employee) {
        return "Employee overload";
    }

    // EXERCISE 1: Overload describe with a Manager parameter. Return "Manager overload".
    // Write your overload below this line.
    private static String describe(Manager manager) {
        return "Manager overload";
    }

    public static void main(String[] args) {
        Manager manager = new Manager();
        Employee employee = manager;

        // The compiler uses the argument's compile-time type to select the overload.
        // The cast gives the third argument expression type Manager.
        System.out.println(describe(manager));
        System.out.println(describe(employee));
        System.out.println(describe((Manager) employee));

        // EXERCISE 2: Run before and after adding the overload. Afterward, expect
        // "Manager overload" on the first line and "Employee overload" on the second.
        // EXERCISE 3: Add a call to describe((Manager) employee). Predict which overload runs.
        // EXERCISE 4: Explain in a comment how the argument's compile-time type selects the overload.
    }
}
