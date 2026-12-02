package clinic.model;

public class Receptionist extends Employee {

    public Receptionist(String nationalId, String name, String personalCode, double baseSalary) {
        super(nationalId, name, personalCode, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.2;
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }
}