public class EmailNotifier implements Notifier {
    private final int failures;
    public int attempts, delivered;

    public EmailNotifier(int failures) { this.failures = failures; }

    public void send(String to, String msg) {
        attempts++;
        if (to.isBlank()) throw new IllegalArgumentException();
        if (attempts <= failures) throw new TemporaryFailure();
        delivered++;
    }
}
