/*
 * Project: Meeting Scheduler with Conflict Detection
 * Package: org.example
 * Files: Meeting.java, Scheduler.java, ConflictChecker.java, Utils.java, Main.java
 */

// Meeting.java
package org.example;

import java.time.LocalDateTime;

public class Meeting {
    private String title;
    private String organizer;
    private LocalDateTime start;
    private LocalDateTime end;

    public Meeting(String title, String organizer, LocalDateTime start, LocalDateTime end) {
        this.title = title;
        this.organizer = organizer;
        this.start = start;
        this.end = end;
    }

    public String getTitle() {
        return title;
    }

    public String getOrganizer() {
        return organizer;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    @Override
    public String toString() {
        return "[" + start + " to " + end + "] " + title + " by " + organizer;
    }
}
