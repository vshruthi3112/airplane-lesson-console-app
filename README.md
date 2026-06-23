# ✈️ Airplane Lesson Manager - Console Application

## Week 1: Java Fundamentals Project

A simple console-based application to manage airplane training lessons. Built using core Java 17 concepts.

---

## 📂 Project Structure

```
src/
├── model/
│   └── Lesson.java              → Data class (OOP + Encapsulation)
├── service/
│   ├── LessonService.java       → Interface (contract definition)
│   └── LessonServiceImpl.java   → Implementation (Collections + Streams)
├── exception/
│   ├── LessonNotFoundException.java      → Checked Exception
│   └── InvalidLessonDataException.java   → Unchecked Exception
├── util/
│   └── ConsoleHelper.java       → Utility (Text Blocks + Static methods)
└── Main.java                    → Entry point (Enhanced Switch + var)
```

---

## 🎯 Java Concepts Demonstrated

| Concept | Where Used | Example |
|---------|-----------|---------|
| **Java 17 - Text Blocks** | `ConsoleHelper.java` | Multi-line menu strings with `"""` |
| **Java 17 - Enhanced Switch** | `Main.java` | Arrow syntax `case "1" ->` |
| **Java 17 - var keyword** | `Main.java` | `var lessons = ...` (type inference) |
| **OOP - Encapsulation** | `Lesson.java` | Private fields + getters/setters |
| **OOP - Polymorphism** | `Main.java` | Interface reference: `LessonService service = new LessonServiceImpl()` |
| **Interfaces** | `LessonService.java` | Defines the contract for lesson operations |
| **Collections - ArrayList** | `LessonServiceImpl.java` | Stores lessons in-memory |
| **Streams - filter()** | `LessonServiceImpl.java` | Search by title, author, model |
| **Streams - findFirst()** | `LessonServiceImpl.java` | Find lesson by ID |
| **Streams - collect()** | `LessonServiceImpl.java` | Collect filtered results |
| **Exception - Checked** | `LessonNotFoundException.java` | Must be caught or declared |
| **Exception - Unchecked** | `InvalidLessonDataException.java` | Runtime validation errors |
| **Exception - try-catch** | `Main.java` | Handling user input errors |

---

## 🚀 How to Run

### Prerequisites
- Java 17 or higher installed
- Terminal / Command Prompt

### Compile and Run

```bash
# Navigate to the src directory
cd src

# Compile all Java files
javac -d ../out model/Lesson.java exception/*.java service/*.java util/ConsoleHelper.java Main.java

# Run the application
java -cp ../out Main
```

---

## 📋 Features

| Feature | Description |
|---------|-------------|
| **List All Lessons** | Displays all lessons in a formatted table |
| **Add New Lesson** | Create a new lesson with all fields |
| **Update Lesson** | Modify an existing lesson by ID |
| **Delete Lesson** | Remove a lesson with confirmation |
| **Search Lesson** | Search by Title, Author, or Aircraft Model |

---

## 🖥️ Sample Output

```
╔══════════════════════════════════════════╗
║      AIRPLANE LESSON MANAGER             ║
╠══════════════════════════════════════════╣
║  1. List All Lessons                     ║
║  2. Add New Lesson                       ║
║  3. Update Lesson                        ║
║  4. Delete Lesson                        ║
║  5. Search Lesson                        ║
║  6. Exit                                 ║
╚══════════════════════════════════════════╝

Enter your choice: 1

--- All Lessons (5 total) ---
+----------------------+--------------+--------------+--------------+-----------------+------------+--------+
| Lesson Title         | Version      | Date Modified| Status       | Author          | Model      | ATA    |
+----------------------+--------------+--------------+--------------+-----------------+------------+--------+
| INTRODUCTION:        | D20913.1     | 2026-06-19   | Unpublished  | Natalie Thao    | Boeing 737 | 00-00  |
| New Lesson           | D20912.1     | 2026-06-19   | Unpublished  | Natalie Thao    | Boeing 737 | -      |
...
```

---

## 📖 Step-by-Step Explanation

### Step 1: Model (Lesson.java)
The `Lesson` class holds all data for one lesson. Fields are **private** (encapsulation) and accessed via **getters/setters**. This is the foundation of OOP.

### Step 2: Exceptions (Custom Exceptions)
Two custom exceptions handle error cases:
- `LessonNotFoundException` (checked) - when a lesson ID doesn't exist
- `InvalidLessonDataException` (unchecked) - when user provides bad data

### Step 3: Interface (LessonService.java)
Defines **what** operations are available without saying **how** they work. This is coding to an interface — a key Java principle.

### Step 4: Implementation (LessonServiceImpl.java)
Implements the interface using an `ArrayList` to store lessons and **Streams** to filter/search them. This is where Collections and Streams shine.

### Step 5: Utility (ConsoleHelper.java)
Uses Java 17 **Text Blocks** (`"""`) for clean multi-line output formatting.

### Step 6: Main (Main.java)
Ties everything together with a menu loop, **enhanced switch**, **var** keyword, and **try-catch** blocks for error handling.

---

## 📌 Key Takeaways

1. **Encapsulation** protects data — always use private fields
2. **Interfaces** define contracts — code to interfaces, not implementations
3. **Streams** make searching/filtering collections elegant and readable
4. **Custom Exceptions** give meaningful error messages to users
5. **Java 17 features** (text blocks, enhanced switch, var) make code cleaner

---

*Built as part of Week 1 Java Fundamentals learning path.*
