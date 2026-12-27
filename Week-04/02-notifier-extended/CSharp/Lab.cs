public static class Lab
{
    private static int errors;

    private static void Check(bool ok, string label)
    {
        Console.WriteLine((ok ? "OK   " : "FAIL ") + label);
        if (!ok) errors++;
    }

    private static void Run(int failures, bool outside)
    {
        var email = new EmailNotifier(failures);
        MetricsNotifier metrics;
        INotifier chain;
        if (outside)
        {
            metrics = new MetricsNotifier(new RetryNotifier(email));
            chain = metrics;
        }
        else
        {
            metrics = new MetricsNotifier(email);
            chain = new RetryNotifier(metrics);
        }

        var app = new BookingFacade(chain);
        string status = app.Reserve("Student1");
        string variant = outside ? "A" : "B";
        Console.WriteLine($"{variant} failures={failures} calls={metrics.Calls} " +
            $"successes={metrics.Successes} attempts={email.Attempts} saved={app.Size} {status}");
        int expected = failures == 0 ? 1 : 2;
        int success = failures < 2 ? 1 : 0;
        Check(app.Size == 1 && email.Attempts == expected &&
            email.Delivered == success &&
            status == (success == 1 ? "CONFIRMED" : "SAVED_UNSENT"),
            "rezervimi dhe dërgimi");
        Check(metrics.Calls == (outside ? 1 : expected) &&
            metrics.Successes == success, "matjet");
    }

    public static int Main(string[] args)
    {
        if (args.Contains("extended")) return ExtendedLab.Run(args.Contains("extra"));
        for (int n = 0; n <= 2; n++)
        {
            Run(n, true);
            Run(n, false);
        }

        var email = new EmailNotifier(0);
        try
        {
            new RetryNotifier(email).Send("", "test");
            Check(false, "duhet përjashtim");
        }
        catch (ArgumentException)
        {
            Check(email.Attempts == 1, "gabimi i përhershëm");
        }

        Console.WriteLine($"FAIL = {errors} / 13");
        return errors == 0 ? 0 : 1;
    }
}
