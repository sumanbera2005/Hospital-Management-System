# Hospital Management System

A console-based Java application for managing patient and doctor records using a modular **Model-View-Controller (MVC)** architecture and the **Generic Repository Pattern**.

---

## Features

* **Patient Management (CRUD):** Add, view all, search by ID, update, and delete patient records.
* **Doctor Management (CRUD):** Add, view all, search by ID, update, and delete doctor records.
* **Strict Data Validation:**
  * Non-blank enforcement for names, ailments, specializations, and room numbers.
  * Age restricted to `0–120`.
  * Phone numbers validated to exactly 10 digits (`[0-9]{10}`).
  * Blood groups validated via case-insensitive regex (`A+`, `A-`, `B+`, `B-`, `AB+`, `AB-`, `O+`, `O-`) and normalized to uppercase.
* **Custom Exception Handling:** Gracefully handles duplicate IDs (`DuplicateRecordException`) and missing records (`RecordNotFoundException`) without crashing the application.
* **Resilient CLI Input:** Automatically re-prompts on invalid integer or blank text entries.

---

## Project Structure

```text
Hospital Management System/
├── out/
│   └── hospital/                     # Compiled bytecode output
├── src/
│   └── hospital/
│       ├── controller/
│       │   └── HospitalController.java
│       ├── exceptions/
│       │   ├── DuplicateRecordException.java
│       │   └── RecordNotFoundException.java
│       ├── interfaces/
│       │   └── IRepository.java
│       ├── model/
│       │   ├── Doctor.java
│       │   ├── Patient.java
│       │   └── Person.java
│       ├── repository/
│       │   ├── DoctorRepository.java
│       │   ├── InMemoryRepository.java
│       │   └── PatientRepository.java
│       ├── view/
│       │   └── ConsoleView.java
│       └── Main.java
└── sources.txt                       # Source file paths for batch compilation
```

---

## Architecture & OOP Highlights

| Package | Purpose |
| :--- | :--- |
| `hospital.model` | Domain entities (`Person` abstract base class, `Patient`, and `Doctor`) with encapsulation and validation. |
| `hospital.interfaces` | Generic `IRepository<T, ID>` contract defining standard CRUD operations. |
| `hospital.repository` | `InMemoryRepository<T, ID>` backed by a `LinkedHashMap`, extended by `PatientRepository` and `DoctorRepository`. |
| `hospital.exceptions` | Custom unchecked exceptions (`DuplicateRecordException`, `RecordNotFoundException`). |
| `hospital.controller` | `HospitalController` mediating between the view and repositories. |
| `hospital.view` | `ConsoleView` providing the interactive menu-driven CLI. |
| `hospital` | `Main` entry point wiring dependencies and launching the application. |

---

## Prerequisites

* **Java Development Kit (JDK) 14 or higher** (uses modern switch expressions `->`, `String.isBlank()`, and try-with-resources).

---

## Getting Started

1. **Navigate to the project root directory:**
   ```bash
   cd "Hospital Management System"
   ```

2. **Compile the project using `sources.txt`:**
   ```bash
   javac -d out @sources.txt
   ```

3. **Run the application:**
   ```bash
   java -cp out hospital.Main
   ```

---

## Menu Overview

```text
========================================
 HOSPITAL MANAGEMENT SYSTEM 
========================================

1. Patient Management
2. Doctor Management
0. Exit
```

Both **Patient Management** and **Doctor Management** provide the following sub-menu:
1. Add
2. View all
3. Search by ID
4. Update
5. Delete
0. Back

---

## Future Enhancements

* **Persistent Storage:** Implement `IRepository` with JDBC (MySQL/PostgreSQL) or JSON/CSV file storage without modifying the controller or view.
* **Appointment Scheduling:** Add an `Appointment` entity linking patients and doctors by ID and date/time.
* **Advanced Search:** Filter records by name, blood group, or specialization.
* **GUI / Web Interface:** Replace `ConsoleView` with a JavaFX or Spring Boot frontend.