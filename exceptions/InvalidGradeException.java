package exceptions;

public class InvalidGradeException extends Exception {

    private final String attemptedRating;

    public InvalidGradeException(String attemptedRating) {
        super("Rating must be between 1 and 5. You entered: " + attemptedRating);
        this.attemptedRating = attemptedRating;
    }

    public String getAttemptedRating() {
        return attemptedRating;
    }
}
