# Java Clinic Management System

A console-based clinic management system developed in Java as an educational project focused on object-oriented programming, file handling, and basic data management.

## Overview

The Clinic Management System provides a command-line interface for managing patients and clinic employees.

The system supports different employee roles, patient registration and processing, payment management, doctor visits, employee salary calculation, and basic reporting.

Employee and patient information is stored in text files, allowing data to be loaded when the application starts and saved when changes are made.

## Features

- Add and manage clinic employees
- Support multiple employee roles:
  - Doctor
  - Receptionist
  - Cashier
  - Supervisor
- Register and manage patients
- Assign patients to doctors
- Manage patient states:
  - Registered
  - Waiting
  - Visited
- Process patient payments
- Manage doctor visits and patient reports
- Calculate employee salaries based on their roles
- Print employee payslips
- Search for employees and patients
- Save and load data using text files
- Console-based menu system

## Main Components

### Person

Base class for people in the system.

### Employee

An abstract class that extends `Person` and defines common employee behavior, including role identification and salary calculation.

### Employee Roles

The system includes four employee types:

- `Doctor`
- `Receptionist`
- `Cashier`
- `Supervisor`

Each role provides its own implementation of salary calculation.

### Patient

Represents patients registered in the clinic and stores information related to their registration, assigned doctor, payment, and visit status.

### PatientState

An enum used to represent the current state of a patient:

- `REGISTERED`
- `WAITING`
- `VISITED`

### ClinicSystem

Handles the main clinic management operations, including employee and patient management, searching, file persistence, and related workflows.

### Main

Provides the console-based user interface and menu system used to interact with the application.

## Concepts Used

This project demonstrates the following Java concepts:

- Classes and Objects
- Encapsulation
- Inheritance
- Abstract Classes
- Abstract Methods
- Polymorphism
- Method Overriding
- Enumerations (`enum`)
- Arrays
- Methods
- Basic Exception Handling
- File I/O
- Searching
- Console Input/Output

## How It Works

The application starts through the `Main` class and provides a console-based menu.

Users can select different operations based on their role and the available system functions.

For example:

- Receptionists can register patients and manage patient information.
- Cashiers can process patient payments.
- Doctors can manage waiting patients and record visit information.
- Supervisors can manage employees and access administrative operations.

Employee salaries are calculated through the `calculateSalary()` method defined in the abstract `Employee` class and implemented differently by each employee type.

## Data Persistence

The application uses text files for storing data instead of a database.

The main data files used by the system are:

```text
employees.txt
patients.txt
```

Employee and patient information is loaded when the system starts and saved when relevant changes are made.

## Project Structure

```text
ClinicManagementSystem/
├── src/
│   └── clinic/
│       ├── Main.java
│       ├── model/
│       │   ├── Person.java
│       │   ├── Employee.java
│       │   ├── Doctor.java
│       │   ├── Receptionist.java
│       │   ├── Cashier.java
│       │   ├── Supervisor.java
│       │   ├── Patient.java
│       │   └── PatientState.java
│       └── service/
│           └── ClinicSystem.java
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK)
- A Java-compatible IDE or terminal
- A command-line environment for running the application

## How to Run

### Using an IDE

Open the project in a Java-compatible IDE and run:

```text
src/clinic/Main.java
```

### Using the Command Line

Compile the Java source files using the installed JDK and run the `Main` class.

The exact compilation command may depend on the project structure and Java environment.

## Usage

When the application starts, it displays the clinic management menu.

Users can select the appropriate operation and provide the required information through the console.

Available operations include:

- Employee management
- Patient registration
- Patient searching
- Payment processing
- Doctor visits
- Patient reports
- Employee salary calculation
- Payslip generation
- Data persistence

## Limitations

This project is designed as an educational Java application and has several limitations:

- Data is stored in text files rather than a database.
- The system uses fixed-size arrays for storing employees and patients.
- The application does not provide a graphical user interface.
- The application does not provide a web-based API.
- Input validation is basic.
- The system does not provide production-level authentication or authorization.
- The project does not include automated unit tests.

## Possible Future Improvements

Possible improvements for a future version include:

- Replace text-file storage with a relational database
- Introduce JDBC or an ORM framework
- Replace fixed-size arrays with more flexible collection structures
- Improve input validation and error handling
- Add automated unit and integration tests
- Separate the console interface from business logic more clearly
- Develop a REST API for web or mobile clients
- Add a graphical or web-based user interface

## License

This project was developed for educational purposes.

No license has been specified for this repository.
