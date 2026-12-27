public sealed class RetryNotifier : INotifier
{
    private readonly INotifier next;

    public RetryNotifier(INotifier next) => this.next = next;

    public void Send(string to, string msg)
    {
        // TODO 2. Riprovo vetëm një herë pas TemporaryFailure.
        next.Send(to, msg);
    }
}
