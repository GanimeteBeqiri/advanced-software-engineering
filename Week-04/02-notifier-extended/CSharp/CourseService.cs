public sealed class CourseService
{
    public string Title { get; }
    public int Seats { get; private set; }
    public CourseService(string title, int seats) { Title = title; Seats = seats; }
    public bool Available() => Seats > 0;
    public void Take() => Seats--;
}
