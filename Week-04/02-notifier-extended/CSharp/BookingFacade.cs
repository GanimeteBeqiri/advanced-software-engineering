public sealed class BookingFacade
{
    private readonly CourseService course;
    private readonly PaymentService payment;
    private readonly ReservationRepository repo;
    private readonly INotifier notifier;
    private readonly Channels channels;
    public int Size => repo.Size;

    public BookingFacade(INotifier n)
        : this(new CourseService("Java Advanced", 1), new PaymentService(true),
               new ReservationRepository(), n) { }

    public BookingFacade(CourseService c, PaymentService p,
                         ReservationRepository db, INotifier n, Channels ch = null)
    {
        course = c;
        payment = p;
        repo = db;
        notifier = n;
        channels = ch;
    }

    public string Reserve(string student) =>
        Reserve(new Reservation.Builder(student, course.Title)
            .Email(student).EmailEnabled(true).Build());

    public string Reserve(Reservation r)
    {
        // TODO 4: kontrollo kursin, dublikatat, kapacitetin dhe pagesën.
        repo.Save(r);
        return NotifyStudent(r);
    }

    private string NotifyStudent(Reservation r)
    {
        if (channels != null) return channels.Send(r);
        try
        {
            if (!r.Mail) return "SAVED_UNSENT";
            notifier.Send(r.Email, r.Course);
            return r.Sms ? "PARTIAL" : "CONFIRMED";
        }
        catch (TemporaryFailure) { return "SAVED_UNSENT"; }
    }
}
