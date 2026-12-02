package clinic.model;

public class Doctor extends Employee {
    private String specialty;

    public Doctor(String nationalId, String name, String personalCode, double baseSalary, String specialty) {
        super(nationalId, name, personalCode, baseSalary);
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public boolean isSpecialist() {
        return specialty != null && !specialty.trim().isEmpty() && !specialty.equalsIgnoreCase("None");
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + (isSpecialist() ? 4000000 : 1500000);
    }

    @Override
    public String getRole() {
        return isSpecialist() ? "Specialist Doctor (" + specialty + ")" : "General Doctor";
    }
}