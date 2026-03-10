# TaskMaster: High-Reliability Java CLI Manager

**TaskMaster** is a robust, terminal-based task management application built with **Java SE (17+)**. This project serves as a technical showcase of **Layered Architecture**, **Defensive Programming**, and **Clean Code** principles, moving beyond a simple CRUD to a production-grade CLI utility.

[Image of software architecture layers model view controller service repository]

---

## Technical Highlights

This application was developed following a strict **SonarLint** compliance workflow to ensure zero technical debt and high maintainability.

### Architecture & Design Patterns
* **Separation of Concerns (SoC):** Implemented using a 4-layer architecture:
    * **Model:** Encapsulated POJOs representing system entities.
    * **Repository:** Handles file-based persistence with robust I/O error recovery.
    * **Service:** Centralizes business logic and data processing.
    * **View (CLI):** Decoupled User Interface focused on UX.
* **Dependency Injection (DI):** Services and UI components receive their dependencies via constructors, ensuring high testability and modularity.

[Image of dependency injection pattern diagram]

###  Resilience & Defensive Programming
* **Parameterized Logging:** Replaced `System.out` and `System.err` with `java.util.logging.Logger`. Implemented **parameterized messages** (`{0}`) to optimize memory allocation and performance.
* **Data Sanitization:** Automatic prevention of file corruption by sanitizing internal delimiters (`;`) in user input, similar to SQL Injection protection.
* **Defensive Copies:** Getters return unmodifiable copies of internal lists to prevent external state mutation.
* **Modern Streams (Java 16+):** Advanced use of the **Stream API** for declarative data processing, including the modern `.toList()` for built-in immutability.

[Image of Java stream map-filter-reduce pipeline]

---

##  Tech Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java 17 (LTS) |