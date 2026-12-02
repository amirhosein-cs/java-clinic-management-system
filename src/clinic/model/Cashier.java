package clinic.model;

public class Cashier extends Employee {

    public Cashier(String nationalId, String name, String personalCode, double baseSalary) {
        super(nationalId, name, personalCode, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.3;
    }

    @Override
    public String getRole() {
        return "Cashier";
    }
}