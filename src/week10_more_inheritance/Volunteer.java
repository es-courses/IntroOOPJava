package week10_more_inheritance;

public class Volunteer extends Employee {
    public static double commission = 300;

    public Volunteer(String name, String email) {
        super(name, email);
    }

    @Override
    public double getPayment() {
        return commission;
    }

    @Override
    public String toString() {
        return super.toString() + "\t[volunteer]";
    }
}
