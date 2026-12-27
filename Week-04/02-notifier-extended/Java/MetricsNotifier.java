public class MetricsNotifier implements Notifier {
    private final Notifier next;
    public int calls, successes;

    public MetricsNotifier(Notifier next) { this.next = next; }

    @Override
    public void send(String to, String msg) {
        calls++;
        next.send(to, msg);
        successes++;
    }
}
