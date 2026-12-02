package clinic.model;

public class Patient extends Person {
    private String patientId;
    private String doctorType;
    private String specialtyNeeded;
    private PatientState state;
    private double billAmount;
    private boolean isPaid;
    private String doctorReport;
    private String assignedDoctorId;
    private String date;

    public Patient(String nationalId, String name, String patientId, String doctorType, String specialtyNeeded, String date) {
        super(nationalId, name);
        this.patientId = patientId;
        this.doctorType = doctorType;
        this.specialtyNeeded = specialtyNeeded;
        this.state = PatientState.REGISTERED;
        this.billAmount = doctorType.equalsIgnoreCase("specialist") ? 500000 : 250000;
        this.isPaid = false;
        this.doctorReport = "None";
        this.assignedDoctorId = "None";
        this.date = date;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public String getSpecialtyNeeded() {
        return specialtyNeeded;
    }

    public PatientState getState() {
        return state;
    }

    public void setState(PatientState state) {
        this.state = state;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public String getDoctorReport() {
        return doctorReport;
    }

    public void setDoctorReport(String doctorReport) {
        this.doctorReport = doctorReport;
    }

    public String getAssignedDoctorId() {
        return assignedDoctorId;
    }

    public void setAssignedDoctorId(String assignedDoctorId) {
        this.assignedDoctorId = assignedDoctorId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}