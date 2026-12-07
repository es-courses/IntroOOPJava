package week10_more_inheritance;

public class ContractWorker extends Employee {
    protected int hoursWorked;
    protected double rate;

    public ContractWorker(String name, String email, int hoursWorked, double rate) {
        super(name, email);
        this.hoursWorked = hoursWorked;
        this.rate = rate;
    }

    @Override
    public double getPayment() {
        return hoursWorked * rate;
    }

    @Override
    public String toString() {
        return super.toString() + "\t[" + hoursWorked + " hours ]";
    }
}

