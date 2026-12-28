# Hospital Management System

A desktop **Hospital Management System (HMS)** built with **Java 8** and **JavaFX**. It provides a graphical interface to manage hospital records across six modules: doctors, facilities, labs, medicines, patients, and staff.

## Features

- **Main Dashboard (`HospitalManagement`)**: Navigation hub displaying the application logo, live clock, and buttons to open each management window in its own stage.
- **Six Management Modules**: Each module opens in a `1000 × 600` JavaFX window with a `TableView` (alternating row colors), a live clock, an input form, and **Add**, **Show Info**, **Find**, **Delete**, and **Exit** controls.
- **Pre-loaded Sample Data**: Ships with sample records in all six modules so the application can be explored immediately on launch.
- **In-Memory Data Sharing**: All modules extend `HospitalManagement` and share static `ArrayList` collections during the session.

## Modules Overview

| Module | Source File | Fields | Search Criteria | Pre-loaded Records | Initial Capacity |
| --- | --- | --- | --- | :---: | :---: |
| Doctors | `src/Doctor.java` | ID, Name, Specialist, Work Time, Qualification, Room No | ID or Specialization (case-insensitive) | 11 | 25 |
| Facilities | `src/Facility.java` | ID, Name | ID (exact match) | 10 | 20 |
| Labs | `src/Lab.java` | ID, Test Name, Cost | ID or Test Name (exact match) | 10 | 25 |
| Medicines | `src/Medicine.java` | ID, Name, Manufacturer, Expiry Date, Cost, Quantity | ID or Name (exact match) | 10 | 100 |
| Patients | `src/Patient.java` | ID, Name, Disease (Diagnosis), Gender, Status, Age | ID, Name, Gender, and/or Status (exact match) | 10 | 100 |
| Staff | `src/Staff.java` | ID, Name, Gender, Designation, Salary | ID, Name, and/or Designation (exact match) | 10 | 100 |

> **Note:** Initial capacities are passed to `ArrayList` constructors in `HospitalManagement.java` and automatically expand as more records are added.

## Project Structure

```text
Hospital-Management-System/
├── .classpath                       # Eclipse classpath (JavaSE-1.8 + javafx/**)
├── .project                         # Eclipse project descriptor (Assignment_Java)
├── .settings/
│   └── org.eclipse.jdt.core.prefs   # JDT compiler settings (Java 1.8)
├── bin/
│   ├── *.class                      # Compiled bytecode
│   └── medical_app.gif              # Logo loaded at runtime by HospitalManagement
├── src/
│   ├── HospitalManagement.java      # Application entry point & main dashboard
│   ├── Doctor.java                  # Doctor management module
│   ├── Facility.java                # Facility management module
│   ├── Lab.java                     # Lab test management module
│   ├── Medicine.java                # Medicine inventory management module
│   ├── Patient.java                 # Patient records management module
│   └── Staff.java                   # Staff management module
└── README.md
```

## Requirements

- **JDK 8** (e.g., Oracle JDK 8 or a JDK 8 distribution that includes JavaFX), **or**
- **JDK 11+** with the standalone [OpenJFX SDK](https://openjfx.io/) (`javafx.controls` module).
- **Eclipse IDE** (optional, pre-configured via `.project` and `.classpath`).

## How to Run

### Option 1: Command Line (JDK 8 with JavaFX bundled)

From the project root directory:

```bash
javac -d bin src/*.java
java -cp bin HospitalManagement
```

### Option 2: Command Line (JDK 11+ with OpenJFX)

Replace `/path/to/javafx-sdk/lib` with your OpenJFX SDK `lib` path:

```bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -d bin src/*.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp bin HospitalManagement
```

> **Resource Note:** `HospitalManagement.java` loads `medical_app.gif` from the classpath (`getClass().getResourceAsStream("medical_app.gif")`). Make sure `medical_app.gif` stays inside your output directory (`bin/`). If you compile into a clean output folder, copy `bin/medical_app.gif` there before running.

### Option 3: Eclipse IDE

1. Open Eclipse and choose **File → Import → General → Existing Projects into Workspace**.
2. Select the repository root folder (`Assignment_Java`) and finish the import.
3. Ensure your workspace JRE is **JavaSE-1.8** with JavaFX available (matching `.classpath`).
4. Right-click `src/HospitalManagement.java` and select **Run As → Java Application**.

## Usage

1. Launch `HospitalManagement` to open the main dashboard.
2. Click any **Manage ...** button to open that module's window.
3. Click **Show \<Module\> Info** to populate the table with all current records.
4. Fill in the form fields and click **Add \<Module\>** to create a new record.
5. Enter one or more supported fields and click **Find \<Module\>** to filter the table.
6. Select a row in the table and click **Delete** to remove that record.
7. Click **Exit** to close the module window (or exit the application from the main dashboard).

## Known Limitations

- **No persistent storage**: All records are stored in memory using static `ArrayList` instances; changes are lost when the application closes.
- **Unvalidated numeric inputs**: Numeric fields (`Room Number`, `Cost`, `Quantity`, `Age`, `Salary`) are parsed with `Integer.parseInt(...)` without catching `NumberFormatException`.
- **Duplicate ID check order**: In `Medicine.addMedicine()` and `Staff.addStaff()`, the duplicate check runs before reading the text from `idField`, so duplicate IDs are not caught.
- **Minor copy-paste messages**: Success alert dialogs in `Patient.java`, `Medicine.java`, and `Staff.java` display the label `facilityList size` instead of their respective list names.
