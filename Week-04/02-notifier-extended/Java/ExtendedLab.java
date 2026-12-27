import java.util.List;

public class ExtendedLab {
    static int errors, tests;
    static final String TITLE = "Java Advanced";
    static final AppConfig cfg = AppConfig.getInstance();

    static void test(String name, boolean ok) {
        tests++;
        System.out.println((ok ? "OK   " : "FAIL ") + name);
        if (!ok) errors++;
    }

    static boolean invalid(Reservation.Builder b) {
        try { b.build(); return false; }
        catch (IllegalArgumentException e) { return true; }
    }

    static Reservation.Builder request(String student) {
        return new Reservation.Builder(student, TITLE)
            .email("student@example.org").emailEnabled(true);
    }

    public static void main(String[] args) {
        test("B1", invalid(request(" ")));
        test("B2", invalid(new Reservation.Builder("Student1", "")
            .email("a@example.org").emailEnabled(true)));
        test("B3", invalid(new Reservation.Builder("Student1", TITLE)));
        test("B4", invalid(request("Student1").smsEnabled(true)));
        test("B5", invalid(request("Student1").email("")));
        var b = request("Student1").priority(true);
        Reservation r = b.build();
        b.priority(false);
        test("B6", r.priority && !b.build().priority);
        test("S1", cfg == AppConfig.getInstance());

        for (int i = 0; i <= 4; i++) {
            var email = new EmailNotifier(i);
            boolean ok = true;
            try { new RetryNotifier(email, cfg).send("Student1", TITLE); }
            catch (TemporaryFailure ex) { ok = false; }
            test("R" + i, email.attempts == Math.min(i + 1, 4)
                    && ok == (i < 4) && email.delivered == (ok ? 1 : 0));
        }

        var log = new LoggingNotifier(new EmailNotifier(1));
        new RetryNotifier(log, cfg).send("Student1", TITLE);
        test("L1", log.logs.equals(List.of("START","FAILED","START","SUCCESS")));
        var outer = new LoggingNotifier(new RetryNotifier(new EmailNotifier(1), cfg));
        outer.send("Student1", TITLE);
        test("L2", outer.logs.equals(List.of("START","SUCCESS")));

        var course = new CourseService(TITLE, 1);
        var pay = new PaymentService(true);
        var mail = new EmailNotifier(0);
        var app = new BookingFacade(course, pay, new ReservationRepository(), mail);
        test("F1", app.reserve(r).equals("CONFIRMED") && course.seats == 0
                && app.size() == 1 && mail.delivered == 1);
        test("F2", app.reserve(r).equals("ALREADY_BOOKED") && pay.calls == 1);
        test("F3", app.reserve("Student2").equals("FULL") && pay.calls == 1
                && mail.attempts == 1 && app.size() == 1);
        var c2 = new CourseService(TITLE, 1);
        var denied = new BookingFacade(c2, new PaymentService(false),
                new ReservationRepository(), mail);
        test("F4", denied.reserve(r).equals("PAYMENT_DECLINED") && c2.seats == 1
                && denied.size() == 0 && mail.attempts == 1);
        var failed = new BookingFacade(new RetryNotifier(new EmailNotifier(4), cfg));
        test("F5", failed.reserve(r).equals("SAVED_UNSENT") && failed.size() == 1);

        if (args.length > 0 && args[0].equals("extra")) {
            var t = new TimingNotifier(new EmailNotifier(1));
            new RetryNotifier(t, cfg).send("Student1", TITLE);
            test("T1", t.nanos.size() == 2);
            var u = new TimingNotifier(new RetryNotifier(new EmailNotifier(1), cfg));
            u.send("Student1", TITLE);
            test("T2", u.nanos.size() == 1);
            var sms = new SmsNotifier();
            var both = request("Student1").smsEnabled(true).phone("000").build();
            var channels = new Channels(new RetryNotifier(new EmailNotifier(4), cfg),
                    sms, cfg);
            var multi = new BookingFacade(new CourseService(TITLE, 1),
                    new PaymentService(true), new ReservationRepository(), channels);
            test("M1", multi.reserve(both).equals("PARTIAL")
                    && sms.delivered == 1 && multi.size() == 1);
            var good = new Channels(new EmailNotifier(0), sms, cfg);
            test("M2", good.send(both).equals("CONFIRMED") && sms.delivered == 2);
        }
        System.out.println("FAIL = " + errors + " / " + tests);
        if (errors > 0) System.exit(1);
    }
}
