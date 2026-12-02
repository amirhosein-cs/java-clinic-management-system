package clinic.model;

public class Supervisor extends Employee {

    public Supervisor(String nationalId, String name, String personalCode, double baseSalary) {
        super(nationalId, name, personalCode, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.8;
    }

    @Override
    public String getRole() {
        return "Supervisor";
    }
}