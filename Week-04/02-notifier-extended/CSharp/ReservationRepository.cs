public sealed class ReservationRepository
{
    private readonly List<Reservation> rows = new();
    public bool Contains(Reservation r) =>
        rows.Any(x => x.Student == r.Student && x.Course == r.Course);
    public void Save(Reservation r) => rows.Add(r);
    public int Size => rows.Count;
}
