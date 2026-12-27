import java.util.List;

public class AdditionalChecks {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        int[] emails = {0};
        int[] messages = {0};
        Channels channels = new Channels(
            (to, msg) -> {
                if (!to.equals("student@example.org")) throw new AssertionError("Wrong email");
                emails[0]++;
            },
            (to, msg) -> {
                if (!to.equals("123")) throw new AssertionError("Wrong phone");
                messages[0]++;
            },
            config);

        Reservation emailOnly = new Reservation.Builder("Student1", "Java Advanced")
            .email("student@example.org").emailEnabled(true).build();
        Reservation smsOnly = new Reservation.Builder("Student2", "Java Advanced")
            .phone("123").smsEnabled(true).build();
        if (!channels.send(emailOnly).equals("CONFIRMED") || emails[0] != 1 || messages[0] != 0) {
            throw new AssertionError("Email-only delivery");
        }
        if (!channels.send(smsOnly).equals("CONFIRMED") || emails[0] != 1 || messages[0] != 1) {
            throw new AssertionError("SMS-only delivery");
        }

        CourseService course = new CourseService("Java Advanced", 1);
        PaymentService payment = new PaymentService(true);
        BookingFacade facade = new BookingFacade(course, payment, new ReservationRepository(), channels);
        Reservation otherCourse = new Reservation.Builder("Student1", "Other")
            .email("student@example.org").emailEnabled(true).build();
        try {
            facade.reserve(otherCourse);
            throw new AssertionError("Unknown course should be rejected");
        } catch (IllegalArgumentException expected) {
            if (payment.calls != 0 || course.seats != 1 || facade.size() != 0) {
                throw new AssertionError("Invalid course must not change state");
            }
        }

        LoggingNotifier log = new LoggingNotifier((to, msg) -> {
            throw new IllegalArgumentException("Invalid destination");
        });
        try {
            log.send("", "");
            throw new AssertionError("Permanent failure should propagate");
        } catch (IllegalArgumentException expected) {
            if (!log.logs.equals(List.of("START", "FAILED"))) {
                throw new AssertionError("Permanent failure should be logged");
            }
        }
        System.out.println("Additional checks passed");
    }
}
