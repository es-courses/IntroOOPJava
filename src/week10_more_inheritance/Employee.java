package week10_more_inheritance;

public abstract class Employee {
    protected String name;
    protected String email;

    public Employee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract double getPayment();

    public String toString() {
        return name + " " + getPayment();
    }
}
