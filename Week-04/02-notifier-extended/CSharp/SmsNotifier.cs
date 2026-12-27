public sealed class SmsNotifier : INotifier
{
    public int Delivered { get; private set; }
    public void Send(string to, string msg)
    {
        if (string.IsNullOrWhiteSpace(to)) throw new ArgumentException();
        Delivered++;
    }
}
