import java.util.ArrayList;
import java.util.List;

public class BookingFacade {
    private final List<String> bookings = new ArrayList<>();
    private final Notifier notifier;

    public BookingFacade(Notifier notifier) { this.notifier = notifier; }

    public String reserve(String student) {
        bookings.add(student);
        try {
            notifier.send(student, "Java Advanced");
            return "CONFIRMED";
        } catch (TemporaryFailure e) {
            return "SAVED_UNSENT";
        }
    }

    public int size() { return bookings.size(); }
}
