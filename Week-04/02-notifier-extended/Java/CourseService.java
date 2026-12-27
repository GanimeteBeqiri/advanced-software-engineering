public class CourseService {
    public final String title;
    public int seats;
    public CourseService(String title, int seats) {
        this.title = title;
        this.seats = seats;
    }
    public boolean available() { return seats > 0; }
    public void take() { seats--; }
}
