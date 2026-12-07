package week10_more_inheritance;

public class Manager extends Employee {
    protected double salary;
    protected double bonus;

    public Manager(String name, String email, double salary, double bonus) {
        super(name, email);
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public double getPayment() {
        return salary + bonus;
    }

    @Override
    public String toString() {
        return super.toString() + "\t[" + salary + ", " +
                bonus + " bonus]";
    }
}
