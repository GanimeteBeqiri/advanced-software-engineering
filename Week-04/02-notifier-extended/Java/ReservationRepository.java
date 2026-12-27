import java.util.ArrayList;
import java.util.List;

public class ReservationRepository {
    private final List<Reservation> rows = new ArrayList<>();

    public boolean contains(Reservation r) {
        return rows.stream().anyMatch(x ->
            x.student.equals(r.student) && x.course.equals(r.course));
    }
    public void save(Reservation r) { rows.add(r); }
    public int size() { return rows.size(); }
}
