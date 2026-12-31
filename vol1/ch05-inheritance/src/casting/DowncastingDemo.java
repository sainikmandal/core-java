package casting;

// javac -d out src/casting/*.java && java -cp out casting.DowncastingDemo
public class DowncastingDemo {
    public static void main(String[] args) {
        Employee employee = new Manager("Sainik", 5000);

        // Exercise 1: Manager manager = employee; fails to compile because employee is declared as Employee.
        // Exercise 3: The explicit cast succeeds because the object is a Manager at runtime.
        Manager manager = (Manager) employee;
        System.out.println(manager.getName() + " has a bonus of " + manager.getBonus());

        // Exercise 2: The same cast compiles but throws when the object is a plain Employee.
        Employee regularEmployee = new Employee("Sam");
        try {
            Manager boss = (Manager) regularEmployee;
            System.out.println(boss.getBonus());
        } catch (ClassCastException exception) {
            System.out.println("Casting " + regularEmployee.getName() + " to Manager throws ClassCastException.");
        }
    }
}
