package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Utils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static LocalDateTime parseDateTime(String input) {
        return LocalDateTime.parse(input, FORMATTER);
    }

    public static void printMeetings(Scheduler scheduler) {
        if (scheduler.getMeetings().isEmpty()) {
            System.out.println("No meetings scheduled.");
            return;
        }
        for (Meeting m : scheduler.getMeetings()) {
            System.out.println(m);
        }
    }

    public static Meeting getMeetingFromUser(Scanner scanner) {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter organizer: ");
        String organizer = scanner.nextLine();

        System.out.print("Enter start time (yyyy-MM-dd HH:mm): ");
        LocalDateTime start = parseDateTime(scanner.nextLine());

        System.out.print("Enter end time (yyyy-MM-dd HH:mm): ");
        LocalDateTime end = parseDateTime(scanner.nextLine());

        return new Meeting(title, organizer, start, end);
    }
}
