package clinic.model;

public abstract class Employee extends Person {
    private String personalCode;
    private double baseSalary;

    public Employee(String nationalId, String name, String personalCode, double baseSalary) {
        super(nationalId, name);
        this.personalCode = personalCode;
        this.baseSalary = baseSalary;
    }

    public String getPersonalCode() {
        return personalCode;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public abstract double calculateSalary();

    public abstract String getRole();
}