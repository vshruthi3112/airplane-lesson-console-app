package service;

import model.Lesson;
import exception.LessonNotFoundException;
import java.util.List;

/**
 * Interface - Demonstrates Interfaces concept.
 * 
 * An interface defines a CONTRACT (what methods must exist)
 * without providing implementation (how they work).
 * 
 * Benefits of using interfaces:
 * - Separates "what" from "how"
 * - Allows multiple implementations (e.g., database vs in-memory)
 * - Makes code testable and flexible
 */
public interface LessonService {

    // Add a new lesson to the system
    void addLesson(Lesson lesson);

    // Update an existing lesson (found by ID)
    void updateLesson(String lessonId, Lesson updatedLesson) throws LessonNotFoundException;

    // Delete a lesson by its ID
    void deleteLesson(String lessonId) throws LessonNotFoundException;

    // Search lessons by title (partial match)
    List<Lesson> searchByTitle(String title);

    // Search lessons by author name
    List<Lesson> searchByAuthor(String author);

    // Search lessons by aircraft model
    List<Lesson> searchByModel(String model);

    // Get all lessons
    List<Lesson> getAllLessons();

    // Get a single lesson by ID
    Lesson getLessonById(String lessonId) throws LessonNotFoundException;
}
