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
        int retries = 0;
        while (true) {
            try {
                next.send(to, msg);
                return;
            } catch (TemporaryFailure e) {
                if (retries++ >= limit) throw e;
            }
        }
    }
}
