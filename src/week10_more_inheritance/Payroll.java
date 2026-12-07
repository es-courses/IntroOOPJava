package week10_more_inheritance;

import java.util.ArrayList;

public class Payroll {
    private ArrayList<Employee> employees;

    public Payroll() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void printPayroll() {
        for (Employee e: employees) {
            System.out.println(e);
        }
    }

    public static void main() {
        Payroll p = new Payroll();
        p.addEmployee(new Clerk("John", "j@a.com", 1200, 10));
        p.addEmployee(new Manager("James", "ja@a.com", 3000, 1500));
        p.addEmployee(new Clerk("Mary", "m@a.com", 1360, 0));
        p.addEmployee(new Clerk("Tom", "t@a.com", 1280, 35));
        p.addEmployee(new ContractWorker("Nick", "n@a.com", 36, 25));
        p.addEmployee(new Volunteer("Mike", "m2@a.com"));
        p.printPayroll();
    }
}
