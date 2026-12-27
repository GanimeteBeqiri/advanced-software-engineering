package lab;

public class TemporaryNotificationException extends RuntimeException {
    public TemporaryNotificationException(String message) {
        super(message);
    }

    public TemporaryNotificationException(String message, Throwable cause) {
        super(message, cause);
    }
}
