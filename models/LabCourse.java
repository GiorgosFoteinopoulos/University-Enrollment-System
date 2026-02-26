package models;

public class LabCourse extends Course {
    private String equipmentRequired;
    private boolean hasAssistant;

    public LabCourse(int courseId, String title, String department, int credits, int capacity, int numSlots,
            String equipmentRequired, boolean hasAssistant) {
        super(courseId, title, department, credits, capacity, numSlots);
        if (equipmentRequired == null || equipmentRequired.isBlank())
            throw new IllegalArgumentException("Equipment description cannot be empty.");
        this.equipmentRequired = equipmentRequired.trim();
        this.hasAssistant = hasAssistant;
    }

    public String getCourseType() {
        return "Lab";
    }

    public String getEquipmentRequired() {
        return equipmentRequired;
    }

    public boolean isHasAssistant() {
        return hasAssistant;
    }

    public void setEquipmentRequired(String equipmentRequired) {
        if (equipmentRequired == null || equipmentRequired.isBlank())
            throw new IllegalArgumentException("Equipment description cannot be empty.");
        this.equipmentRequired = equipmentRequired;
    }

    public void setHasAssistant(boolean hasAssistant) {
        this.hasAssistant = hasAssistant;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Equipment: %s | Teaching Assistant: %s",
                equipmentRequired,
                hasAssistant ? "Yes" : "No");
    }
}
