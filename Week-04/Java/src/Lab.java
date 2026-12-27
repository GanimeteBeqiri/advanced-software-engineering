public class Lab {
    static int errors;
    static void check(boolean ok, String label) {
        System.out.println((ok ? "OK   " : "FAIL ") + label);
        if (!ok) errors++;
    }

    static void run(int failures, boolean outside) {
        EmailNotifier email = new EmailNotifier(failures);
        MetricsNotifier metrics = new MetricsNotifier(outside ? new RetryNotifier(email) : email);
        Notifier chain = outside ? metrics : new RetryNotifier(metrics);
        BookingFacade app = new BookingFacade(chain);
        String status = app.reserve("Student1");
        System.out.printf("%s failures=%d calls=%d successes=%d attempts=%d saved=%d %s%n",
                          outside ? "A" : "B", failures, metrics.calls, metrics.successes,
                          email.attempts, app.size(), status);
        int expected = failures == 0 ? 1 : 2;
        int success = failures < 2 ? 1 : 0;
        check(app.size() == 1 && email.attempts == expected &&
                email.delivered == success && status.equals(success == 1 ?
                "CONFIRMED" : "SAVED_UNSENT"), "rezervimi dhe dërgimi");
        check(metrics.calls == (outside ? 1 : expected) &&
                 metrics.successes == success, "matjet");
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 2; n++) {
            run(n, true);
            run(n, false);
        }
        EmailNotifier email = new EmailNotifier(0);
        try {
            new RetryNotifier(email).send("", "test");
            check(false, "duhet përjashtim");
        } catch (IllegalArgumentException e) {
            check(email.attempts == 1, "gabimi i përhershëm");
        }
        System.out.println("FAIL = " + errors + " / 13");
        if (errors > 0) throw new AssertionError("Kontrolloni TODO");
    }
}
