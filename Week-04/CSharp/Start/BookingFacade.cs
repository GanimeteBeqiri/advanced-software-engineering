public sealed class BookingFacade
{
    private readonly List<string> bookings = new();
    private readonly INotifier notifier;
    public int Size => bookings.Count;

    public BookingFacade(INotifier notifier) => this.notifier = notifier;

    public string Reserve(string student)
    {
        bookings.Add(student);
        try
        {
            notifier.Send(student, "Java Advanced");
            return "CONFIRMED";
        }
        catch (TemporaryFailure)
        {
            return "SAVED_UNSENT";
        }
    }
}
