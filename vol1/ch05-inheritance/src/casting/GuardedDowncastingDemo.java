package casting;

// javac -d out src/casting/*.java && java -cp out casting.GuardedDowncastingDemo
public class GuardedDowncastingDemo {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Sam"),
            new Manager("Sainik", 5000),
            new Manager("Alex", 3000)
        };

        for (int i = 0; i < staff.length; i++) {
            if (staff[i] instanceof Manager) {
                // The guard confirms the object is a Manager (or a subclass), so this cast succeeds.
                Manager boss = (Manager) staff[i];
                System.out.println(boss.getName() + " has a bonus of " + boss.getBonus());
            } else {
                System.out.println("Skipping " + staff[i].getName());
            }
        }
    }
}
