public sealed class RetryNotifier : INotifier
{
    private readonly INotifier next;
    private readonly int limit;

    public RetryNotifier(INotifier next, AppConfig config = null)
    {
        this.next = next;
        limit = config?.MaxRetries ?? 1;
    }

    public void Send(string to, string msg)
    {
        // TODO 2b: përgjithëso riprovimin duke përdorur limit.
        try { next.Send(to, msg); }
        catch (TemporaryFailure) { next.Send(to, msg); }
    }
}
