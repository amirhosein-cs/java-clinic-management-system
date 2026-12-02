\# Java Clinic Management System



A console-based clinic management system developed in Java as an educational project focused on object-oriented programming, file handling, and basic data management.



\## Overview



The Clinic Management System provides a command-line interface for managing patients and clinic employees. The system supports different employee roles, patient registration and processing, payment management, doctor visits, and employee salary calculation.



The application stores employee and patient information in text files so that data can be loaded when the application starts and saved when changes are made.



\## Features



\- Add and manage clinic employees

\- Support multiple employee roles:

&#x20; - Doctor

&#x20; - Receptionist

&#x20; - Cashier

&#x20; - Supervisor

\- Register and manage patients

\- Assign patients to doctors

\- Manage patient states:

&#x20; - Registered

&#x20; - Waiting

&#x20; - Visited

\- Process patient payments

\- Manage doctor visits and patient reports

\- Calculate employee salaries based on their roles

\- Print employee payslips

\- Search for employees and patients

\- Save and load data using text files

\- Console-based menu system



\## Main Components



\### Person



Base class for people in the system.



\### Employee



An abstract class that extends `Person` and defines common employee behavior such as role identification and salary calculation.



\### Employee Roles



The system includes four employee types:



\- `Doctor`

\- `Receptionist`

\- `Cashier`

\- `Supervisor`



Each role provides its own implementation of salary calculation.



\### Patient



Represents patients registered in the clinic and stores information related to their registration, assigned doctor, payment, and visit status.



\### PatientState



An enum used to represent the current state of a patient:



\- `REGISTERED`

\- `WAITING`

\- `VISITED`



\### ClinicSystem



Handles the main clinic management operations, including employee and patient management, searching, file persistence, and related workflows.



\### Main



Provides the console-based user interface and menu system used to interact with the application.



\## Concepts Used



This project demonstrates the following Java concepts:



\- Classes and Objects

\- Encapsulation

\- Inheritance

\- Abstract Classes

\- Abstract Methods

\- Polymorphism

\- Method Overriding

\- Enumerations (`enum`)

\- Arrays

\- Methods

\- Basic Exception Handling

\- File I/O

\- Searching

\- Console Input/Output



\## How It Works



The application starts through the `Main` class and provides a console-based menu.



Different operations are available depending on the selected employee role.



Patients can be registered by the receptionist, payments can be processed by the cashier, and doctors can manage waiting patients and record visit information. Supervisors can manage employees and access additional reports and administrative operations.



Employee salaries are calculated through the `calculateSalary()` method defined in the abstract `Employee` class and implemented differently by each employee type.



\## Data Persistence



The application uses text files for storing data instead of a database.



The main data files used by the system are:



```text

employees.txt

patients.txt

```



Employee and patient information is loaded when the system starts and saved when relevant changes are made.



\## Project Structure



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



\## Requirements



\- Java Development Kit (JDK)

\- A Java-compatible IDE or terminal

\- A command-line environment for running the application



\## How to Run



Compile the Java source files and run the `Main` class.



If using an IDE such as Visual Studio Code, open the project folder and run:



```text

src/clinic/Main.java

```



Alternatively, the project can be compiled and executed from the command line using the installed JDK.



\## Usage



When the application starts, it displays the clinic management menu.



Users can select the appropriate operation and provide the required information through the console.



The available operations include employee management, patient registration, payment processing, doctor visits, reporting, and payslip generation.



\## Limitations



This project is designed as an educational Java application and has several limitations:



\- Data is stored in text files rather than a database.

\- The system uses fixed-size arrays for storing employees and patients.

\- The application does not provide a graphical user interface.

\- The application does not implement a web-based API.

\- Input validation is basic.

\- The system does not provide a production-level authentication or authorization mechanism.

\- The project does not include automated unit tests.



\## Possible Future Improvements



Possible improvements for a future version include:



\- Replace text-file storage with a relational database

\- Introduce JDBC or an ORM framework

\- Replace fixed-size arrays with more flexible collection structures

\- Improve input validation and error handling

\- Add automated unit and integration tests

\- Separate the console interface from business logic more clearly

\- Develop a REST API for web or mobile clients

\- Add a graphical or web-based user interface



\## License



This project was developed for educational purposes.



No license has been specified for this repository.

