package dynamicdispatch;

public class DynamicDispatchDemo {
    private static class Employee {
        public String getRole() {
            return "Employee";
        }
    }

    private static class Manager extends Employee {
        // EXERCISE 1: Override getRole() with @Override and return "Manager".
        // Write your override below this line.
        @Override
        public String getRole() {
            return "Manager";
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        Employee manager = new Manager();

        Employee[] staff = {employee, manager};
        for (Employee person : staff) {
            // Java uses each object's runtime type to select the getRole() implementation.
            System.out.println(person.getRole());
        }

        // EXERCISE 2: Run before and after adding the override. Afterward, expect
        // "Employee" on the first line and "Manager" on the second.
        // EXERCISE 3: Put both references in an Employee[] and replace the two calls with an enhanced for loop.
        // EXERCISE 4: Explain in a comment how the object's runtime type selects the implementation.
    }
}
