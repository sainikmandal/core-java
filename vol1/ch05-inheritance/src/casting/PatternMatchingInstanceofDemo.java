package casting;

// javac -d out src/casting/*.java && java -cp out casting.PatternMatchingInstanceofDemo
public class PatternMatchingInstanceofDemo {
    public static void main(String[] args) {
        // Exercise 1: Try a Manager, a plain Employee, and a null reference.
        Employee[] staff = {new Manager("Sainik", 5000), new Employee("Sam"), null};

        for (Employee employee : staff) {
            // Exercise 2: Java 16 finalized pattern matching for instanceof. It combines the
            // type check and variable declaration, removing the need for a separate cast.
            if (employee instanceof Manager boss) {
                System.out.println(boss.getName() + " has a bonus of " + boss.getBonus());
            } else if (employee != null) {
                System.out.println("Skipping " + employee.getName());
            } else {
                // Exercise 3: null never matches the pattern, so no boss variable is bound.
                System.out.println("Skipping null");
            }
        }
    }
}
