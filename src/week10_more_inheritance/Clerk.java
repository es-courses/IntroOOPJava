package week10_more_inheritance;

public class Clerk extends Employee {
    public static double overtimeRate = 20.0;
    protected double salary;
    protected int overtimeHours;

    public Clerk(String name, String email, double salary, int overtimeHours) {
        super(name, email);
        this.salary = salary;
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double getPayment() {
        return salary + (overtimeHours * overtimeRate);
    }

    @Override
    public String toString() {
        return super.toString() + "\t[" + salary + ", " +
                overtimeHours + " overtime hours]";
    }
}
