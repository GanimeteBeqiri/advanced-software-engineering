public class BookingFacade {
    private final CourseService course;
    private final PaymentService payment;
    private final ReservationRepository repo;
    private final Notifier notifier;
    private final Channels channels;

    public BookingFacade(Notifier n) {
        this(new CourseService("Java Advanced", 1),
             new PaymentService(true), new ReservationRepository(), n);
    }

    public BookingFacade(CourseService c, PaymentService p,
                         ReservationRepository db, Notifier n) {
        course = c;
        payment = p;
        repo = db;
        notifier = n;
        channels = null;
    }

    public BookingFacade(CourseService c, PaymentService p,
                         ReservationRepository db, Channels ch) {
        course = c;
        payment = p;
        repo = db;
        channels = ch;
        notifier = null;
    }

    public int size() { return repo.size(); }

    public String reserve(String student) {
        return reserve(new Reservation.Builder(student, course.title)
            .email(student).emailEnabled(true).build());
    }

    public String reserve(Reservation r) {
        if (!course.title.equals(r.course)) throw new IllegalArgumentException("Unknown course");
        if (repo.contains(r)) return "ALREADY_BOOKED";
        if (!course.available()) return "FULL";
        if (!payment.pay()) return "PAYMENT_DECLINED";
        repo.save(r);
        course.take();
        return notifyStudent(r);
    }

    private String notifyStudent(Reservation r) {
        if (channels != null) return channels.send(r);
        try {
            if (!r.mail) return "SAVED_UNSENT";
            notifier.send(r.email, r.course);
            return r.sms ? "PARTIAL" : "CONFIRMED";
        } catch (TemporaryFailure e) {
            return "SAVED_UNSENT";
        }
    }
}
