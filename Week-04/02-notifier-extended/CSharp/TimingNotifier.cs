using System.Diagnostics;

public sealed class TimingNotifier : INotifier
{
    private readonly INotifier next;
    public List<long> Nanos { get; } = new();
    public TimingNotifier(INotifier next) => this.next = next;

    public void Send(string to, string msg)
    {
        // TODO 5: mat edhe dështimet në nanosekonda.
        next.Send(to, msg);
    }
}
