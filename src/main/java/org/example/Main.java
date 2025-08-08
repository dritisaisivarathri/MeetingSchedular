package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scheduler scheduler = new Scheduler();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Meeting Scheduler ---");
            System.out.println("1. Add Meeting");
            System.out.println("2. View Meetings");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    Meeting meeting = Utils.getMeetingFromUser(scanner);
                    if (scheduler.hasConflict(meeting)) {
                        System.out.println("❌ Conflict detected. Meeting not added.");
                    } else {
                        scheduler.addMeeting(meeting);
                        System.out.println("✅ Meeting scheduled successfully.");
                    }
                    break;
                case "2":
                    Utils.printMeetings(scheduler);
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
