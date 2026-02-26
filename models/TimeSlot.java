package models;

import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TimeSlot {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private String day;
    private LocalTime startTime;
    private LocalTime endTime;
    private String room;

    public TimeSlot(String day, String startTime, String endTime, String room) {
        if (day == null || day.isBlank())
            throw new IllegalArgumentException("Day cannot be empty.");
        if (startTime == null || startTime.isBlank())
            throw new IllegalArgumentException("Start time cannot be empty.");
        if (endTime == null || endTime.isBlank())
            throw new IllegalArgumentException("End time cannot be empty.");
        if (room == null || room.isBlank())
            throw new IllegalArgumentException("Room cannot be empty.");

        LocalTime parsedStart;
        LocalTime parsedEnd;

        try {
            parsedStart = LocalTime.parse(startTime, FORMATTER);
            parsedEnd = LocalTime.parse(endTime, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Times must be in HH:mm format. Received: \"" + startTime + "\", \"" + endTime + "\"");
        }
        if (!parsedEnd.isAfter(parsedStart))
            throw new IllegalArgumentException(
                    "End time (" + endTime + ") must be after start time (" + startTime + ").");

        this.day = day.trim();
        this.startTime = parsedStart;
        this.endTime = parsedEnd;
        this.room = room.trim();
    }

    public boolean conflictsWith(TimeSlot other) {
        if (other == null)
            return false;

        if (!this.day.equalsIgnoreCase(other.day))
            return false;

        return this.startTime.isBefore(other.endTime)
                && this.endTime.isAfter(other.startTime);
    }

    public long getDurationMinutes() {
        return Duration.between(startTime, endTime).toMinutes();
    }

    public String getDay() {
        return day;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getRoom() {
        return room;
    }

    public String getStartTimeFormatted() {
        return startTime.format(FORMATTER);
    }

    public String getEndTimeFormatted() {
        return endTime.format(FORMATTER);
    }

    @Override
    public String toString() {
        return String.format("%s %s–%s (%d min) | Room: %s",
                day,
                startTime.format(FORMATTER),
                endTime.format(FORMATTER),
                getDurationMinutes(),
                room);
    }
}
