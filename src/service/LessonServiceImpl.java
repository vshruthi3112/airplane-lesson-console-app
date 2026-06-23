package service;

import model.Lesson;
import exception.LessonNotFoundException;
import exception.InvalidLessonDataException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * LessonServiceImpl - Implements the LessonService interface.
 * 
 * Demonstrates:
 * - Interface implementation (implements keyword)
 * - Collections (ArrayList to store lessons)
 * - Streams (filtering and searching lessons)
 * - Exception Handling (throwing custom exceptions)
 */
public class LessonServiceImpl implements LessonService {

    // Collection - ArrayList stores our lessons in memory
    private final List<Lesson> lessons = new ArrayList<>();

    /**
     * Add a new lesson.
     * Validates input data before adding.
     */
    @Override
    public void addLesson(Lesson lesson) {
        // Validation - throw exception if data is invalid
        if (lesson.getTitle() == null || lesson.getTitle().isBlank()) {
            throw new InvalidLessonDataException("Lesson title cannot be empty!");
        }
        if (lesson.getLessonId() == null || lesson.getLessonId().isBlank()) {
            throw new InvalidLessonDataException("Lesson ID cannot be empty!");
        }

        lessons.add(lesson);
    }

    /**
     * Update an existing lesson by ID.
     * Uses Streams to find the lesson, then updates its fields.
     */
    @Override
    public void updateLesson(String lessonId, Lesson updatedLesson) throws LessonNotFoundException {
        // Stream - find the lesson by ID
        Lesson existing = lessons.stream()
                .filter(l -> l.getLessonId().equalsIgnoreCase(lessonId))
                .findFirst()
                .orElseThrow(() -> new LessonNotFoundException(
                        "Lesson with ID '" + lessonId + "' not found!"));

        // Update the fields
        existing.setTitle(updatedLesson.getTitle());
        existing.setDateModified(updatedLesson.getDateModified());
        existing.setStatus(updatedLesson.getStatus());
        existing.setAuthor(updatedLesson.getAuthor());
        existing.setAircraftModel(updatedLesson.getAircraftModel());
        existing.setAta(updatedLesson.getAta());
    }

    /**
     * Delete a lesson by ID.
     * Uses removeIf with a lambda expression.
     */
    @Override
    public void deleteLesson(String lessonId) throws LessonNotFoundException {
        // First check if lesson exists
        boolean exists = lessons.stream()
                .anyMatch(l -> l.getLessonId().equalsIgnoreCase(lessonId));

        if (!exists) {
            throw new LessonNotFoundException("Lesson with ID '" + lessonId + "' not found!");
        }

        // removeIf - removes elements matching the condition (lambda)
        lessons.removeIf(l -> l.getLessonId().equalsIgnoreCase(lessonId));
    }

    /**
     * Search lessons by title using Streams.
     * Supports partial matching (contains).
     */
    @Override
    public List<Lesson> searchByTitle(String title) {
        // Stream pipeline: filter → collect
        return lessons.stream()
                .filter(l -> l.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Search lessons by author using Streams.
     */
    @Override
    public List<Lesson> searchByAuthor(String author) {
        return lessons.stream()
                .filter(l -> l.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Search lessons by aircraft model using Streams.
     */
    @Override
    public List<Lesson> searchByModel(String model) {
        return lessons.stream()
                .filter(l -> l.getAircraftModel().toLowerCase().contains(model.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Get all lessons - returns the full list.
     */
    @Override
    public List<Lesson> getAllLessons() {
        return new ArrayList<>(lessons);  // Return a copy to protect internal list
    }

    /**
     * Get a single lesson by its ID.
     * Demonstrates Optional with Streams.
     */
    @Override
    public Lesson getLessonById(String lessonId) throws LessonNotFoundException {
        return lessons.stream()
                .filter(l -> l.getLessonId().equalsIgnoreCase(lessonId))
                .findFirst()
                .orElseThrow(() -> new LessonNotFoundException(
                        "Lesson with ID '" + lessonId + "' not found!"));
    }
}
