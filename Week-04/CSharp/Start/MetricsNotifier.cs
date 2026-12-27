public sealed class MetricsNotifier : INotifier
{
    private readonly INotifier next;
    public int Calls { get; private set; }
    public int Successes { get; private set; }

    public MetricsNotifier(INotifier next) => this.next = next;

    public void Send(string to, string msg)
    {
        // TODO 1. Numëro thirrjet dhe sukseset.
        next.Send(to, msg);
    }
}
