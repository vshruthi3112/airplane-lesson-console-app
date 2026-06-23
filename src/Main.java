import model.Lesson;
import service.LessonService;
import service.LessonServiceImpl;
import exception.LessonNotFoundException;
import exception.InvalidLessonDataException;
import util.ConsoleHelper;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Main class - Entry point of the Airplane Lesson Manager application.
 * 
 * Demonstrates:
 * - Java 17 Enhanced Switch (arrow syntax ->)
 * - var keyword (local variable type inference)
 * - Exception Handling (try-catch-finally)
 * - OOP: Creating objects and calling methods through interface reference
 */
public class Main {

    // Interface reference (Polymorphism) - variable type is interface, object is implementation
    private static final LessonService lessonService = new LessonServiceImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n Welcome to Airplane Lesson Manager!");

        // Load some sample data to start with
        loadSampleData();

        // Main application loop
        var running = true;  // var keyword - Java 10+ feature, type inferred as boolean

        while (running) {
            ConsoleHelper.printMenu();
            System.out.print("Enter your choice: ");

            try {
                var choice = scanner.nextLine().trim();  // var inferred as String

                // Enhanced Switch (Java 17) - cleaner syntax with arrow notation
                switch (choice) {
                    case "1" -> listAllLessons();
                    case "2" -> addNewLesson();
                    case "3" -> updateLesson();
                    case "4" -> deleteLesson();
                    case "5" -> searchLesson();
                    case "6" -> {
                        running = false;
                        System.out.println("\nGoodbye!✈️\n");
                    }
                    default -> ConsoleHelper.printError("Invalid choice. Please enter 1-6.");
                }
            } catch (Exception e) {
                ConsoleHelper.printError("Unexpected error: " + e.getMessage());
            }
        }

        // Finally block equivalent - cleanup
        scanner.close();
    }

    /**
     * List all lessons in a formatted table.
     * Demonstrates: Collections iteration, Streams (count).
     */
    private static void listAllLessons() {
        var lessons = lessonService.getAllLessons();  // var inferred as List<Lesson>

        if (lessons.isEmpty()) {
            System.out.println("\nNo lessons found. Add one first!");
            return;
        }

        System.out.println("\n--- All Lessons (" + lessons.size() + " total) ---");
        ConsoleHelper.printTableHeader();

        // forEach with method reference
        lessons.forEach(System.out::println);

        ConsoleHelper.printTableFooter();
    }

    /**
     * Add a new lesson with user input.
     * Demonstrates: Object creation, Exception handling (try-catch).
     */
    private static void addNewLesson() {
        System.out.println("\n--- Add New Lesson ---");

        try {
            System.out.print("Lesson ID (e.g., D20913.1): ");
            var lessonId = scanner.nextLine().trim();

            System.out.print("Title: ");
            var title = scanner.nextLine().trim();

            System.out.print("Status (Published/Unpublished): ");
            var status = scanner.nextLine().trim();

            System.out.print("Author: ");
            var author = scanner.nextLine().trim();

            System.out.print("Aircraft Model (e.g., Boeing 737-800): ");
            var model = scanner.nextLine().trim();

            System.out.print("ATA Number (e.g., 00-00): ");
            var ata = scanner.nextLine().trim();

            // Create new Lesson object (OOP - instantiation)
            var lesson = new Lesson(lessonId, title,
                    LocalDate.now(), status, author, model, ata);

            // Add lesson through the service (Interface method call)
            lessonService.addLesson(lesson);

            ConsoleHelper.printSuccess("Lesson '" + title + "' added successfully!");

        } catch (InvalidLessonDataException e) {
            // Catch our custom exception
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Update an existing lesson.
     * Demonstrates: Exception handling with custom exceptions.
     */
    private static void updateLesson() {
        System.out.println("\n--- Update Lesson ---");

        try {
            System.out.print("Enter Lesson ID to update: ");
            var lessonId = scanner.nextLine().trim();

            // First, show the current lesson
            var existing = lessonService.getLessonById(lessonId);
            System.out.println("Current lesson: ");
            ConsoleHelper.printTableHeader();
            System.out.println(existing);
            ConsoleHelper.printTableFooter();

            System.out.println("\nEnter new values (press Enter to keep current value):");

            System.out.print("New Title [" + existing.getTitle() + "]: ");
            var title = scanner.nextLine().trim();
            if (title.isEmpty()) title = existing.getTitle();

            System.out.print("New Status [" + existing.getStatus() + "]: ");
            var status = scanner.nextLine().trim();
            if (status.isEmpty()) status = existing.getStatus();

            System.out.print("New Author [" + existing.getAuthor() + "]: ");
            var author = scanner.nextLine().trim();
            if (author.isEmpty()) author = existing.getAuthor();

            System.out.print("New Model [" + existing.getAircraftModel() + "]: ");
            var model = scanner.nextLine().trim();
            if (model.isEmpty()) model = existing.getAircraftModel();

            System.out.print("New ATA [" + existing.getAta() + "]: ");
            var ata = scanner.nextLine().trim();
            if (ata.isEmpty()) ata = existing.getAta();

            // Create updated lesson object
            var updatedLesson = new Lesson(lessonId, title,
                    LocalDate.now(), status, author, model, ata);

            lessonService.updateLesson(lessonId, updatedLesson);

            ConsoleHelper.printSuccess("Lesson '" + lessonId + "' updated successfully!");

        } catch (LessonNotFoundException e) {
            // Catch custom checked exception
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Delete a lesson by ID.
     * Demonstrates: Exception handling, user confirmation.
     */
    private static void deleteLesson() {
        System.out.println("\n--- Delete Lesson ---");

        try {
            System.out.print("Enter Lesson ID to delete: ");
            var lessonId = scanner.nextLine().trim();

            // Show lesson before deleting
            var lesson = lessonService.getLessonById(lessonId);
            System.out.println("Lesson to delete: " + lesson.getTitle());

            System.out.print("Are you sure? (yes/no): ");
            var confirm = scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                lessonService.deleteLesson(lessonId);
                ConsoleHelper.printSuccess("Lesson '" + lessonId + "' deleted successfully!");
            } else {
                System.out.println("Delete cancelled.");
            }

        } catch (LessonNotFoundException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Search lessons by different criteria.
     * Demonstrates: Streams (used in service), Enhanced switch.
     */
    private static void searchLesson() {
        ConsoleHelper.printSearchMenu();
        System.out.print("Enter search option: ");
        var option = scanner.nextLine().trim();

        List<Lesson> results;

        // Enhanced Switch Expression (Java 17)
        switch (option) {
            case "1" -> {
                System.out.print("Enter title to search: ");
                var keyword = scanner.nextLine().trim();
                results = lessonService.searchByTitle(keyword);
            }
            case "2" -> {
                System.out.print("Enter author name: ");
                var keyword = scanner.nextLine().trim();
                results = lessonService.searchByAuthor(keyword);
            }
            case "3" -> {
                System.out.print("Enter aircraft model: ");
                var keyword = scanner.nextLine().trim();
                results = lessonService.searchByModel(keyword);
            }
            default -> {
                ConsoleHelper.printError("Invalid search option.");
                return;
            }
        }

        // Display search results
        if (results.isEmpty()) {
            System.out.println("\nNo lessons found matching your search.");
        } else {
            System.out.println("\n--- Search Results (" + results.size() + " found) ---");
            ConsoleHelper.printTableHeader();
            results.forEach(System.out::println);
            ConsoleHelper.printTableFooter();
        }
    }

    /**
     * Load sample data matching the screenshot.
     * This pre-populates the application with example lessons.
     */
    private static void loadSampleData() {
        lessonService.addLesson(new Lesson("1.1", "INTRODUCTION:",
                 LocalDate.of(2026, 6, 19), "Unpublished",
                "John Doe", "Boeing 737-800", "00-00")); 

        lessonService.addLesson(new Lesson("1.2", "New Lesson",
                LocalDate.of(2026, 6, 19), "Unpublished",
                "Jane Smith", "Boeing 737-800", "-"));

        lessonService.addLesson(new Lesson("1.3", "New Lesson",
                LocalDate.of(2026, 6, 18), "Unpublished",
                "Alice Johnson", "Boeing 787-9", "24-"));

        lessonService.addLesson(new Lesson("1.4", "INTRODUCTION:",
                LocalDate.of(2026, 6, 18), "Unpublished",
                "JOhn Doe", "Boeing 787-9", "00-00"));

        lessonService.addLesson(new Lesson("1.5", "Testing Initial State",
                LocalDate.of(2026, 6, 17), "Unpublished",
                "Alice Johnson", "Boeing 787-9", "24-00"));

        System.out.println("✓ Loaded 5 sample lessons.");
    }
}
