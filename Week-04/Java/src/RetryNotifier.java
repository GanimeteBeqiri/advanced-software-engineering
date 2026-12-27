public class RetryNotifier implements Notifier {
    private final Notifier next;

    public RetryNotifier(Notifier next) { this.next = next; }

    @Override
    public void send(String to, String msg) {
        try {
            next.send(to, msg);
        } catch (TemporaryFailure e) {
            next.send(to, msg);
        }
    }
}
