public class RetryNotifier implements Notifier {
    private final Notifier next;
    private final int limit;

    public RetryNotifier(Notifier n) { this(n, 1); }
    public RetryNotifier(Notifier n, AppConfig c) { this(n, c.maxRetries); }
    private RetryNotifier(Notifier n, int count) {
        next = n;
        limit = count;
    }

    public void send(String to, String msg) {
        // TODO 2b: përdor limit duke ruajtur sjelljen e vjetër.
        try { next.send(to, msg); }
        catch (TemporaryFailure e) { next.send(to, msg); }
    }
}
