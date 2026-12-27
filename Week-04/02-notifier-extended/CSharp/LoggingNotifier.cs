public sealed class LoggingNotifier : INotifier
{
    private readonly INotifier next;
    public List<string> Logs { get; } = new();
    public LoggingNotifier(INotifier next) => this.next = next;

    public void Send(string to, string msg)
    {
        // TODO 3: regjistro START dhe rezultatin, përcill gabimin.
        next.Send(to, msg);
    }
}
