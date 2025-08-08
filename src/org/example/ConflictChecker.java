package org.example;

public class ConflictChecker {
    public static boolean isConflict(Meeting a, Meeting b) {
        return a.getStart().isBefore(b.getEnd()) && b.getStart().isBefore(a.getEnd());
    }
}
