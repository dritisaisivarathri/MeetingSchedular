package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

1class Scheduler {
    private List<Meeting> meetings = new ArrayList<>();
    private static final String DATA_FILE = "data/meetings.dat";

    public Scheduler() {
        loadMeetings();
    }

    public void addMeeting(Meeting meeting) {
        meetings.add(meeting);
        saveMeetings();
    }

    public List<Meeting> getMeetings() {
        return meetings;
    }

    public boolean hasConflict(Meeting newMeeting) {
        for (Meeting m : meetings) {
            if (ConflictChecker.isConflict(m, newMeeting)) {
                return true;
            }
        }
        return false;
    }

    private void saveMeetings() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(meetings);
        } catch (IOException e) {
            System.out.println("Failed to save meetings.");
        }
    }

    @SuppressWarnings("unchecked")
    private void loadMeetings() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            meetings = (List<Meeting>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load meetings.");
        }
    }
}
