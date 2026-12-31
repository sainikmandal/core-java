package overridingmethods;

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee employee = new Employee("Sam", 50000);
        Manager manager = new Manager("Sainik", 70000);
        manager.setBonus(5000);

        Employee[] staff = {employee, manager};
        for (Employee person : staff) {
            // Java picks the overrides based on the object's runtime type, so a Manager
            // runs Manager methods even through an Employee reference.
            System.out.println(person.getName() + " (" + person.getRole() + ") earns " + person.getSalary());
        }

        // EXERCISE 5: Set the manager's bonus to 5000 before the loop. Check that the manager now earns 75000.
        // EXERCISE 6: Include getRole() in the loop output. Explain in a comment why the Manager methods run
        // even though the loop variable is declared as Employee.
    }
}
