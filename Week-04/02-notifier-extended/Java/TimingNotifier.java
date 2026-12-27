import java.util.ArrayList;
import java.util.List;

public class TimingNotifier implements Notifier {
    private final Notifier next;
    public final List<Long> nanos = new ArrayList<>();
    public TimingNotifier(Notifier n) { next = n; }

    public void send(String to, String msg) {
        long start = System.nanoTime();
        try {
            next.send(to, msg);
        } finally {
            nanos.add(System.nanoTime() - start);
        }
    }
}
