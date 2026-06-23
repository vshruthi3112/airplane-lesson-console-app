package exception;

/**
 * Custom Exception - Demonstrates Exception Handling concept.
 * 
 * This is a CHECKED exception (extends Exception).
 * It is thrown when a lesson cannot be found by ID or title.
 * 
 * Why custom exceptions?
 * - They make error messages more meaningful
 * - They allow specific error handling with try-catch
 * - They follow Java best practices for domain-specific errors
 */
public class LessonNotFoundException extends Exception {

    // Constructor that accepts a custom error message
    public LessonNotFoundException(String message) {
        super(message);  // Pass message to parent Exception class
    }
}
