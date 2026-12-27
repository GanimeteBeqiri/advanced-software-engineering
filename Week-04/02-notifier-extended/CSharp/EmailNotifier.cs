public sealed class EmailNotifier : INotifier
{
    private readonly int failures;
    public int Attempts { get; private set; }
    public int Delivered { get; private set; }

    public EmailNotifier(int failures) => this.failures = failures;

    public void Send(string to, string msg)
    {
        Attempts++;
        if (string.IsNullOrWhiteSpace(to)) throw new ArgumentException();
        if (Attempts <= failures) throw new TemporaryFailure();
        Delivered++;
    }
}
