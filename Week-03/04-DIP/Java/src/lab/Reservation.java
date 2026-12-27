package lab;

import java.util.*;

final class Reservation {
    private final String student;
    private final String course;
    private final int cents;
    private final int durationMinutes;

    Reservation(String student, String course, int cents) {
        this(student, course, cents, 30);
    }

    private Reservation(String student, String course, int cents, int durationMinutes) {
        this.student = student;
        this.course = course;
        this.cents = cents;
        this.durationMinutes = durationMinutes;
    }

    public String student() { return student; }

    public String course() { return course; }

    public int cents() { return cents; }

    public int durationMinutes() { return durationMinutes; }

    static Builder builder(String student, String course, int cents) {
        return new Builder(student, course, cents);
    }

    static final class Builder {
        private final String student;
        private final String course;
        private final int cents;
        private int durationMinutes = 30;

        private Builder(String student, String course, int cents) {
            this.student = student;
            this.course = course;
            this.cents = cents;
        }

        Builder durationMinutes(int durationMinutes) {
            this.durationMinutes = durationMinutes;
            return this;
        }

        Reservation build() {
            if (durationMinutes <= 0) {
                throw new IllegalArgumentException("Kohëzgjatja duhet të jetë pozitive");
            }
            return new Reservation(student, course, cents, durationMinutes);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Reservation)) return false;
        Reservation other = (Reservation) obj;
        return Objects.equals(student, other.student)
            && Objects.equals(course, other.course)
            && Objects.equals(cents, other.cents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, course, cents);
    }
}
