package overridingmethods;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double salary) {
        super(name, salary);
    }

    // EXERCISE 2: Add a private double bonus field and a public setBonus(double bonus) method.
    // EXERCISE 3: Override getSalary() using @Override. Return the base salary from super.getSalary() plus the bonus.
   // EXERCISE 4: Override getRole() using @Override and return "Manager".
    // Write your code below this line.
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    @Override
    public double getSalary() {
        return super.getSalary() + bonus;
    }
    @Override
    public String getRole() {
      return "Manager";
    }
}
