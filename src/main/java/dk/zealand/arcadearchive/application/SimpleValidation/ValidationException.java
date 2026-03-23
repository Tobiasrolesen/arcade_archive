package dk.zealand.arcadearchive.application.SimpleValidation;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
