public class ExtendedLab {
    static int errors, tests;
    static readonly String TITLE = "Java Advanced";
    static readonly AppConfig cfg = AppConfig.GetInstance();

    static void test(String name, bool ok) {
        tests++;
        Console.WriteLine((ok ? "OK   " : "FAIL ") + name);
        if (!ok) errors++;
    }

    static bool invalid(Reservation.Builder b) {
        try { b.Build(); return false; }
        catch (ArgumentException) { return true; }
    }

    static Reservation.Builder request(String student) {
        return new Reservation.Builder(student, TITLE)
            .Email("student@example.Org").EmailEnabled(true);
    }

    public static int Run(bool extra) {
        test("B1", invalid(request(" ")));
        test("B2", invalid(new Reservation.Builder("Student1", "")
            .Email("a@example.org").EmailEnabled(true)));
        test("B3", invalid(new Reservation.Builder("Student1", TITLE)));
        test("B4", invalid(request("Student1").SmsEnabled(true)));
        test("B5", invalid(request("Student1").Email("")));
        var b = request("Student1").Priority(true);
        Reservation r = b.Build();
        b.Priority(false);
        test("B6", r.Priority && !b.Build().Priority);
        test("S1", cfg == AppConfig.GetInstance());

        for (int i = 0; i <= 4; i++) {
            var email = new EmailNotifier(i);
            bool ok = true;
            try { new RetryNotifier(email, cfg).Send("Student1", TITLE); }
            catch (TemporaryFailure) { ok = false; }
            test("R" + i, email.Attempts == Math.Min(i + 1, 4)
                    && ok == (i < 4) && email.Delivered == (ok ? 1 : 0));
        }

        var log = new LoggingNotifier(new EmailNotifier(1));
        new RetryNotifier(log, cfg).Send("Student1", TITLE);
        test("L1", log.Logs.SequenceEqual(new string[] {"START","FAILED","START","SUCCESS"}));
        var outer = new LoggingNotifier(new RetryNotifier(new EmailNotifier(1), cfg));
        outer.Send("Student1", TITLE);
        test("L2", outer.Logs.SequenceEqual(new string[] {"START","SUCCESS"}));

        var course = new CourseService(TITLE, 1);
        var pay = new PaymentService(true);
        var mail = new EmailNotifier(0);
        var app = new BookingFacade(course, pay, new ReservationRepository(), mail);
        test("F1", app.Reserve(r).Equals("CONFIRMED") && course.Seats == 0
                && app.Size == 1 && mail.Delivered == 1);
        test("F2", app.Reserve(r).Equals("ALREADY_BOOKED") && pay.Calls == 1);
        test("F3", app.Reserve("Student2").Equals("FULL") && pay.Calls == 1
                && mail.Attempts == 1 && app.Size == 1);
        var c2 = new CourseService(TITLE, 1);
        var denied = new BookingFacade(c2, new PaymentService(false),
                new ReservationRepository(), mail);
        test("F4", denied.Reserve(r).Equals("PAYMENT_DECLINED") && c2.Seats == 1
                && denied.Size == 0 && mail.Attempts == 1);
        var failed = new BookingFacade(new RetryNotifier(new EmailNotifier(4), cfg));
        test("F5", failed.Reserve(r).Equals("SAVED_UNSENT") && failed.Size == 1);

        if (extra) {
            var t = new TimingNotifier(new EmailNotifier(1));
            new RetryNotifier(t, cfg).Send("Student1", TITLE);
            test("T1", t.Nanos.Count == 2);
            var u = new TimingNotifier(new RetryNotifier(new EmailNotifier(1), cfg));
            u.Send("Student1", TITLE);
            test("T2", u.Nanos.Count == 1);
            var sms = new SmsNotifier();
            var both = request("Student1").SmsEnabled(true).Phone("000").Build();
            var channels = new Channels(new RetryNotifier(new EmailNotifier(4), cfg),
                    sms, cfg);
            var multi = new BookingFacade(new CourseService(TITLE, 1),
                    new PaymentService(true), new ReservationRepository(), null, channels);
            test("M1", multi.Reserve(both).Equals("PARTIAL")
                    && sms.Delivered == 1 && multi.Size == 1);
            var good = new Channels(new EmailNotifier(0), sms, cfg);
            test("M2", good.Send(both).Equals("CONFIRMED") && sms.Delivered == 2);
        }
        Console.WriteLine("FAIL = " + errors + " / " + tests);
        return errors == 0 ? 0 : 1;
    }
}
