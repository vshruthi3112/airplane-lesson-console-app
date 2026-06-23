package model;

import java.time.LocalDate;

/**
 * Lesson class - Demonstrates OOP concepts:
 * - Encapsulation: private fields with public getters/setters
 * - Java 17: using modern Java features
 * 
 * Each Lesson represents an airplane training lesson with properties
 * matching the Lesson Manager system (Title, Date, Status, Author, Model, ATA).
 */
public class Lesson {

    // Private fields - Encapsulation (data hiding)
    private String lessonId;
    private String title;
    private LocalDate dateModified;
    private String status;
    private String author;
    private String aircraftModel;
    private String ata;

    // Constructor - initializes a new Lesson object
    public Lesson(String lessonId, String title,
                  LocalDate dateModified, String status, String author,
                  String aircraftModel, String ata) {
        this.lessonId = lessonId;
        this.title = title;
        this.dateModified = dateModified;
        this.status = status;
        this.author = author;
        this.aircraftModel = aircraftModel;
        this.ata = ata;
    }

    // Getters and Setters - controlled access to private fields

    public String getLessonId() {
        return lessonId;
    }

    public void setLessonId(String lessonId) {
        this.lessonId = lessonId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDateModified() {
        return dateModified;
    }

    public void setDateModified(LocalDate dateModified) {
        this.dateModified = dateModified;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAircraftModel() {
        return aircraftModel;
    }

    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }

    public String getAta() {
        return ata;
    }

    public void setAta(String ata) {
        this.ata = ata;
    }

    // toString() - provides a readable format when printing a Lesson
    @Override
    public String toString() {
        return String.format("| %-20s | %-12s | %-12s | %-15s | %-10s | %-6s |",
                title, dateModified, status, author, aircraftModel, ata);
    }
}
