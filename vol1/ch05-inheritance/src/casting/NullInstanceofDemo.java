package casting;

// javac -d out src/casting/*.java && java -cp out casting.NullInstanceofDemo
public class NullInstanceofDemo {
    public static void main(String[] args) {
        Employee x = null;
        System.out.println("With x set to null:");
        System.out.println("x instanceof Manager: " + (x instanceof Manager));
        System.out.println("x instanceof Employee: " + (x instanceof Employee));

        x = new Manager("Sainik", 5000);
        System.out.println("With x set to a Manager:");
        System.out.println("x instanceof Manager: " + (x instanceof Manager));
        System.out.println("x instanceof Employee: " + (x instanceof Employee));

        x = null;
        Manager boss = (Manager) x;
        System.out.println("Casting null to Manager gives: " + boss);
        try {
            System.out.println(boss.getBonus());
        } catch (NullPointerException exception) {
            System.out.println("Calling getBonus() on null throws NullPointerException.");
        }
    }
}
