public sealed class MetricsNotifier : INotifier
{
    private readonly INotifier next;
    public int Calls { get; private set; }
    public int Successes { get; private set; }

    public MetricsNotifier(INotifier next) => this.next = next;

    public void Send(string to, string msg)
    {
        Calls++;
        next.Send(to, msg);
        Successes++;
    }
}
