package clinic;

import clinic.model.*;
import clinic.service.ClinicSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ClinicSystem system = new ClinicSystem();
        Scanner scanner = new Scanner(System.in);

        boolean active = true;

        while (active) {

            System.out.println("\n=== CLINIC MANAGEMENT SYSTEM ===");
            System.out.println("1. Supervisor Panel");
            System.out.println("2. Doctor Panel");
            System.out.println("3. Receptionist Panel");
            System.out.println("4. Cashier Panel");
            System.out.println("5. Print Employee Payslip");
            System.out.println("6. Exit");
            System.out.print("Select User Type: ");

            int selection = scanner.nextInt();
            scanner.nextLine();

            switch (selection) {

                case 1:

                    System.out.print("Enter Supervisor Code: ");
                    String supCode = scanner.nextLine();

                    Employee sup = system.findEmployee(supCode);

                    if (sup instanceof Supervisor) {

                        boolean subActive = true;

                        while (subActive) {

                            System.out.println("\n--- Supervisor Dashboard ---");
                            System.out.println("1. Add Employee");
                            System.out.println("2. Get Staff Lists");
                            System.out.println("3. Get Daily Waiting List");
                            System.out.println("4. Get Specific Doctor's Patient List");
                            System.out.println("5. View Patient Invoice & Report");
                            System.out.println("6. Generate Report (Monthly Admissions)");
                            System.out.println("7. Order Cashier to Distribute Salaries");
                            System.out.println("8. Back");
                            System.out.print("Option: ");

                            int opt = scanner.nextInt();
                            scanner.nextLine();

                            if (opt == 1) {

                                System.out.print("Enter Name: ");
                                String name = scanner.nextLine();

                                System.out.print("Enter National ID: ");
                                String nid = scanner.nextLine();

                                System.out.print("Enter Personal Code: ");
                                String pcode = scanner.nextLine();

                                System.out.print("Enter Base Salary: ");
                                double base = scanner.nextDouble();
                                scanner.nextLine();

                                System.out.println("Select Role:");
                                System.out.println("1. Doctor");
                                System.out.println("2. Receptionist");
                                System.out.println("3. Cashier");

                                int roleOpt = scanner.nextInt();
                                scanner.nextLine();

                                if (roleOpt == 1) {

                                    System.out.print("Enter Specialty (write None for General): ");
                                    String spec = scanner.nextLine();

                                    system.addEmployee(
                                            new Doctor(nid, name, pcode, base, spec));

                                } else if (roleOpt == 2) {

                                    system.addEmployee(
                                            new Receptionist(nid, name, pcode, base));

                                } else if (roleOpt == 3) {

                                    system.addEmployee(
                                            new Cashier(nid, name, pcode, base));

                                }

                                System.out.println("Staff added successfully!");

                            } else if (opt == 2) {

                                System.out.println("\n--- All Clinic Employees ---");

                                Employee[] emps = system.getEmployees();

                                for (int i = 0; i < system.getEmployeeCount(); i++) {

                                    System.out.println(
                                            emps[i].getPersonalCode()
                                                    + " - "
                                                    + emps[i].getName()
                                                    + " ["
                                                    + emps[i].getRole()
                                                    + "]");

                                }

                            } else if (opt == 3) {

                                System.out.print("Enter Date (YYYY-MM-DD): ");
                                String date = scanner.nextLine();

                                System.out.println("\n--- Waiting Queue ---");

                                Patient[] pats = system.getPatients();

                                for (int i = 0; i < system.getPatientCount(); i++) {

                                    if (pats[i].getDate().equals(date)
                                            && pats[i].getState() == PatientState.WAITING) {

                                        System.out.println(
                                                "ID: "
                                                        + pats[i].getPatientId()
                                                        + " | Name: "
                                                        + pats[i].getName()
                                                        + " | Doctor: "
                                                        + pats[i].getAssignedDoctorId());

                                    }
                                }
                                                            } else if (opt == 4) {

                                System.out.print("Enter Doctor Personal Code: ");
                                String docId = scanner.nextLine();

                                System.out.print("Enter Date (YYYY-MM-DD): ");
                                String date = scanner.nextLine();

                                System.out.println("\n--- Patients Visited by Dr. " + docId + " on " + date + " ---");

                                Patient[] pats = system.getPatients();

                                for (int i = 0; i < system.getPatientCount(); i++) {

                                    if (pats[i].getAssignedDoctorId().equals(docId)
                                            && pats[i].getDate().equals(date)) {

                                        System.out.println(
                                                "ID: "
                                                        + pats[i].getPatientId()
                                                        + " | Name: "
                                                        + pats[i].getName()
                                                        + " | State: "
                                                        + pats[i].getState());

                                    }
                                }

                            } else if (opt == 5) {

                                System.out.print("Enter Patient ID: ");
                                String pid = scanner.nextLine();

                                Patient pat = system.findPatient(pid);

                                if (pat != null) {

                                    System.out.println("Invoice Paid: " + pat.isPaid()
                                            + " | Amount: " + pat.getBillAmount());

                                    System.out.println("Diagnosis/Report: "
                                            + pat.getDoctorReport());

                                } else {

                                    System.out.println("Not found!");

                                }

                            } else if (opt == 6) {

                                System.out.print("Enter Year & Month (YYYY-MM): ");
                                String ym = scanner.nextLine();

                                int count = 0;

                                Patient[] pats = system.getPatients();

                                for (int i = 0; i < system.getPatientCount(); i++) {

                                    if (pats[i].getDate().startsWith(ym)) {
                                        count++;
                                    }

                                }

                                System.out.println("Total admissions in " + ym + ": " + count);

                            } else if (opt == 7) {

                                system.setSalariesPaid(true);

                                System.out.println(
                                        "Order issued. Cashier can now execute payouts.");

                            } else if (opt == 8) {

                                subActive = false;

                            }
                        }

                    } else {

                        System.out.println("Access Denied!");

                    }

                    break;

                case 2:

                    System.out.print("Enter Doctor Personal Code: ");

                    String docCode = scanner.nextLine();

                    Employee doc = system.findEmployee(docCode);

                    if (doc instanceof Doctor) {

                        boolean subActive = true;

                        while (subActive) {

                            System.out.println("\n--- Doctor Dashboard ---");
                            System.out.println("1. View Current Waiting Queue");
                            System.out.println("2. Visit Next Patient");
                            System.out.println("3. Back");
                            System.out.print("Option: ");

                            int opt = scanner.nextInt();
                            scanner.nextLine();
                                                        if (opt == 1) {

                                Patient[] pats = system.getPatients();

                                for (int i = 0; i < system.getPatientCount(); i++) {

                                    if (pats[i].getAssignedDoctorId().equals(docCode)
                                            && pats[i].getState() == PatientState.WAITING) {

                                        System.out.println(
                                                "ID: "
                                                        + pats[i].getPatientId()
                                                        + " | Name: "
                                                        + pats[i].getName());

                                    }
                                }

                            } else if (opt == 2) {

                                Patient nextPat = null;

                                Patient[] pats = system.getPatients();

                                for (int i = 0; i < system.getPatientCount(); i++) {

                                    if (pats[i].getAssignedDoctorId().equals(docCode)
                                            && pats[i].getState() == PatientState.WAITING) {

                                        nextPat = pats[i];
                                        break;

                                    }
                                }

                                if (nextPat != null) {

                                    System.out.println("Visiting Patient: " + nextPat.getName());

                                    System.out.print("Enter Diagnosis Report: ");
                                    String rep = scanner.nextLine();

                                    nextPat.setDoctorReport(rep);
                                    nextPat.setState(PatientState.VISITED);

                                    system.saveData();

                                    System.out.println("Patient visited and removed from waitlist.");

                                } else {

                                    System.out.println("No patients in queue.");

                                }

                            } else if (opt == 3) {

                                subActive = false;

                            }
                        }

                    } else {

                        System.out.println("Access Denied!");

                    }

                    break;

                case 3:

                    System.out.print("Enter Receptionist Personal Code: ");
                    String repCode = scanner.nextLine();

                    Employee rep = system.findEmployee(repCode);

                    if (rep instanceof Receptionist) {

                        boolean subActive = true;

                        while (subActive) {

                            System.out.println("\n--- Receptionist Dashboard ---");
                            System.out.println("1. Add Patient");
                            System.out.println("2. Back");
                            System.out.print("Option: ");

                            int opt = scanner.nextInt();
                            scanner.nextLine();

                            if (opt == 1) {

                                System.out.print("Enter Name: ");
                                String name = scanner.nextLine();

                                System.out.print("Enter National ID: ");
                                String nid = scanner.nextLine();

                                System.out.print("Enter Patient Code: ");
                                String pid = scanner.nextLine();

                                System.out.print("Doctor Type (general / specialist): ");
                                String type = scanner.nextLine();

                                String spec = "None";

                                if (type.equalsIgnoreCase("specialist")) {

                                    System.out.print("Enter required specialty: ");
                                    spec = scanner.nextLine();

                                }

                                System.out.print("Enter Registration Date (YYYY-MM-DD): ");
                                String rdate = scanner.nextLine();

                                system.addPatient(
                                        new Patient(nid, name, pid, type, spec, rdate));

                                System.out.println(
                                        "Patient successfully registered! Patient must now clear invoice with cashier.");

                            } else if (opt == 2) {

                                subActive = false;

                            }
                        }

                    } else {

                        System.out.println("Access Denied!");

                    }

                    break;
                                    case 4:

                    System.out.print("Enter Cashier Personal Code: ");
                    String cashCode = scanner.nextLine();

                    Employee cash = system.findEmployee(cashCode);

                    if (cash instanceof Cashier) {

                        boolean subActive = true;

                        while (subActive) {

                            System.out.println("\n--- Cashier Dashboard ---");
                            System.out.println("1. Receive Patient Payment");
                            System.out.println("2. Disburse Salaries (Requires Supervisor's Order)");
                            System.out.println("3. Back");
                            System.out.print("Option: ");

                            int opt = scanner.nextInt();
                            scanner.nextLine();

                            if (opt == 1) {

                                System.out.print("Enter Patient ID: ");
                                String pid = scanner.nextLine();

                                Patient pat = system.findPatient(pid);

                                if (pat != null) {

                                    if (pat.getState() == PatientState.REGISTERED && !pat.isPaid()) {

                                        System.out.println("Total Amount Due: " + pat.getBillAmount());

                                        System.out.print("Accept payment? (y/n): ");
                                        String ans = scanner.nextLine();

                                        if (ans.equalsIgnoreCase("y")) {

                                            pat.setPaid(true);

                                            System.out.print("Assign to which Doctor Code? ");
                                            String docId = scanner.nextLine();

                                            pat.setAssignedDoctorId(docId);
                                            pat.setState(PatientState.WAITING);

                                            system.saveData();

                                            System.out.println("Payment processed. Patient added to waitlist.");
                                        }

                                    } else {

                                        System.out.println("Invoice already paid or patient is further in workflow.");

                                    }

                                } else {

                                    System.out.println("Patient not found!");

                                }

                            } else if (opt == 2) {

                                if (system.isSalariesPaid()) {

                                    System.out.println("Salaries paid based on specialized roles:");

                                    Employee[] emps = system.getEmployees();

                                    for (int i = 0; i < system.getEmployeeCount(); i++) {

                                        System.out.println(
                                                "Code: " + emps[i].getPersonalCode()
                                                        + " | " + emps[i].getName()
                                                        + " | Calculated Salary: "
                                                        + emps[i].calculateSalary());

                                    }

                                    system.setSalariesPaid(false);

                                } else {

                                    System.out.println("Error: No official order has been issued by the supervisor yet!");

                                }

                            } else if (opt == 3) {

                                subActive = false;

                            }

                        }

                    } else {

                        System.out.println("Access Denied!");

                    }

                    break;
                                    case 5:

                    System.out.print("Enter Personal Code to print payslip: ");
                    String empCode = scanner.nextLine();

                    Employee target = system.findEmployee(empCode);

                    if (target != null) {

                        System.out.print("Enter Month: ");
                        String monthName = scanner.nextLine();

                        System.out.println("\n========================================");
                        System.out.println("              PAYSLIP - " + monthName.toUpperCase());
                        System.out.println("========================================");
                        System.out.println("Name:          " + target.getName());
                        System.out.println("National ID:   " + target.getNationalId());
                        System.out.println("Code:          " + target.getPersonalCode());
                        System.out.println("Role:          " + target.getRole());
                        System.out.println("Base Salary:   " + target.getBaseSalary());
                        System.out.println("Net Salary:    " + target.calculateSalary());
                        System.out.println("========================================");

                    } else {

                        System.out.println("Employee code not found!");

                    }

                    break;

                case 6:

                    active = false;
                    System.out.println("Closing Clinic Database...");
                    break;

                default:

                    System.out.println("Invalid selection!");
            }
        }

        scanner.close();
    }
}   