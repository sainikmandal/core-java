package casting;

class Manager extends Employee {
    private final double bonus;

    Manager(String name, double bonus) {
        super(name);
        this.bonus = bonus;
    }

    double getBonus() {
        return bonus;
    }
}
