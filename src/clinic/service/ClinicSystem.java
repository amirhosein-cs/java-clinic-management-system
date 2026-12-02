package clinic.service;

import clinic.model.*;
import java.io.*;

public class ClinicSystem {

    private Employee[] employees = new Employee[200];
    private Patient[] patients = new Patient[1000];

    private int employeeCount = 0;
    private int patientCount = 0;

    private boolean salariesPaid = false;

    private final String EMP_FILE = "employees.txt";
    private final String PAT_FILE = "patients.txt";

    public ClinicSystem() {
        loadData();
    }

    public void addEmployee(Employee emp) {
        if (employeeCount < employees.length) {
            employees[employeeCount++] = emp;
            saveData();
        }
    }

    public void addPatient(Patient pat) {
        if (patientCount < patients.length) {
            patients[patientCount++] = pat;
            saveData();
        }
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public Patient[] getPatients() {
        return patients;
    }

    public int getPatientCount() {
        return patientCount;
    }

    public Employee findEmployee(String personalCode) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getPersonalCode().equals(personalCode)) {
                return employees[i];
            }
        }
        return null;
    }

    public Patient findPatient(String patientId) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getPatientId().equals(patientId)) {
                return patients[i];
            }
        }
        return null;
    }

    public void setSalariesPaid(boolean state) {
        salariesPaid = state;
    }

    public boolean isSalariesPaid() {
        return salariesPaid;
    }
        public void saveData() {
        try {
            BufferedWriter empWriter = new BufferedWriter(new FileWriter(EMP_FILE));

            for (int i = 0; i < employeeCount; i++) {
                Employee emp = employees[i];
                String specialty = "None";

                if (emp instanceof Doctor) {
                    specialty = ((Doctor) emp).getSpecialty();
                }

                empWriter.write(
                        emp.getRole() + "," +
                        emp.getNationalId() + "," +
                        emp.getName() + "," +
                        emp.getPersonalCode() + "," +
                        emp.getBaseSalary() + "," +
                        specialty
                );

                empWriter.newLine();
            }

            empWriter.close();

            BufferedWriter patWriter = new BufferedWriter(new FileWriter(PAT_FILE));

            for (int i = 0; i < patientCount; i++) {
                Patient pat = patients[i];

                patWriter.write(
                        pat.getNationalId() + "," +
                        pat.getName() + "," +
                        pat.getPatientId() + "," +
                        pat.getDoctorType() + "," +
                        pat.getSpecialtyNeeded() + "," +
                        pat.getState().name() + "," +
                        pat.getBillAmount() + "," +
                        pat.isPaid() + "," +
                        pat.getDoctorReport() + "," +
                        pat.getAssignedDoctorId() + "," +
                        pat.getDate()
                );

                patWriter.newLine();
            }

            patWriter.close();

        } catch (IOException e) {
            System.out.println("Error writing files.");
        }
    }
        public void loadData() {
        employeeCount = 0;
        patientCount = 0;

        File empFile = new File(EMP_FILE);

        if (empFile.exists()) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(empFile));

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] tokens = line.split(",");

                    if (tokens.length >= 6) {
                        String role = tokens[0];
                        String nid = tokens[1];
                        String name = tokens[2];
                        String pcode = tokens[3];
                        double base = Double.parseDouble(tokens[4]);
                        String spec = tokens[5];

                        if (role.startsWith("Supervisor")) {
                            employees[employeeCount++] =
                                    new Supervisor(nid, name, pcode, base);

                        } else if (role.startsWith("Specialist") || role.startsWith("General")) {
                            employees[employeeCount++] =
                                    new Doctor(nid, name, pcode, base, spec);

                        } else if (role.startsWith("Receptionist")) {
                            employees[employeeCount++] =
                                    new Receptionist(nid, name, pcode, base);

                        } else if (role.startsWith("Cashier")) {
                            employees[employeeCount++] =
                                    new Cashier(nid, name, pcode, base);
                        }
                    }
                }

                reader.close();

            } catch (Exception e) {
                System.out.println("Error reading employee file.");
            }

        } else {
            employees[employeeCount++] =
                    new Supervisor("0000000000", "Admin", "100", 10000000);
        }

        File patFile = new File(PAT_FILE);

        if (patFile.exists()) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(patFile));

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] tokens = line.split(",");

                    if (tokens.length >= 11) {

                        String nid = tokens[0];
                        String name = tokens[1];
                        String pid = tokens[2];
                        String docType = tokens[3];
                        String spec = tokens[4];
                        PatientState state = PatientState.valueOf(tokens[5]);
                        double bill = Double.parseDouble(tokens[6]);
                        boolean isPaid = Boolean.parseBoolean(tokens[7]);
                        String report = tokens[8];
                        String docId = tokens[9];
                        String date = tokens[10];

                        Patient pat =
                                new Patient(nid, name, pid, docType, spec, date);

                        pat.setState(state);
                        pat.setBillAmount(bill);
                        pat.setPaid(isPaid);
                        pat.setDoctorReport(report);
                        pat.setAssignedDoctorId(docId);

                        patients[patientCount++] = pat;
                    }
                }

                reader.close();

            } catch (Exception e) {
                System.out.println("Error reading patient file.");
            }
        }
    }
}