package exception;

/**
 * Custom Exception for invalid lesson data input.
 * 
 * This is an UNCHECKED exception (extends RuntimeException).
 * It is thrown when user provides invalid data (empty title, bad version format, etc.)
 * 
 * Checked vs Unchecked:
 * - Checked (Exception): Must be caught or declared with 'throws' keyword
 * - Unchecked (RuntimeException): Optional to catch, usually programming errors
 */
public class InvalidLessonDataException extends RuntimeException {

    public InvalidLessonDataException(String message) {
        super(message);
    }
}
