public sealed class Channels
{
    private readonly INotifier email, sms;
    private readonly AppConfig config;

    public Channels(INotifier e, INotifier s, AppConfig c)
    {
        email = e;
        sms = s;
        config = c;
    }

    private bool Attempt(INotifier n, string to, string msg)
    {
        try { n.Send(to, msg); return true; }
        catch (TemporaryFailure) { return false; }
    }

    public string Send(Reservation r)
    {
        // TODO 6: trajto kanalet veçmas.
        return "TODO";
    }
}
