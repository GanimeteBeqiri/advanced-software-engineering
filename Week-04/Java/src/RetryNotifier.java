public class RetryNotifier implements Notifier {
    private final Notifier next;

    public RetryNotifier(Notifier next) { this.next = next; }

    @Override
    public void send(String to, String msg) {
        // TODO 2. Riprovo vetëm një herë pas TemporaryFailure.
        next.send(to, msg);
    }
}
