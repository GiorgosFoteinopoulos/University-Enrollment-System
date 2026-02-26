package models;

public class LectureCourse extends Course {
    private boolean hasRecording;
    private boolean guestSpeakers;

    public LectureCourse(int courseId, String title, String department, int credits, int capacity, int numSlots,
            boolean hasRecording, boolean guestSpeakers) {
        super(courseId, title, department, credits, capacity, numSlots);
        this.hasRecording = hasRecording;
        this.guestSpeakers = guestSpeakers;
    }

    public String getCourseType() {
        return "Lecture";
    }

    public boolean isHasRecording() {
        return hasRecording;
    }

    public boolean isGuestSpeakers() {
        return guestSpeakers;
    }

    public void setHasRecording(boolean hasRecording) {
        this.hasRecording = hasRecording;
    }

    public void setGuestSpeakers(boolean guestSpeakers) {
        this.guestSpeakers = guestSpeakers;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Recorded: %s | Guest Speakers: %s",
                hasRecording ? "Yes" : "No",
                guestSpeakers ? "Yes" : "No");
    }
}
