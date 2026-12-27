public final class Reservation {
    public final String student, course, email, phone;
    public final boolean mail, sms, priority;

    private Reservation(Builder b) {
        student = b.student.trim();
        course = b.course.trim();
        email = b.email;
        phone = b.phone;
        mail = b.mail;
        sms = b.sms;
        priority = b.priority;
    }

    public static class Builder {
        private final String student, course;
        private String email, phone;
        private boolean mail, sms, priority;

        public Builder(String s, String c) { student = s; course = c; }
        public Builder email(String v) { email = v; return this; }
        public Builder phone(String v) { phone = v; return this; }
        public Builder smsEnabled(boolean v) { sms = v; return this; }
        public Builder emailEnabled(boolean v) { mail = v; return this; }
        public Builder priority(boolean v) { priority = v; return this; }
        private boolean blank(String s) { return s == null || s.isBlank(); }

        public Reservation build() {
            if (blank(student)) throw new IllegalArgumentException("Student is required");
            if (blank(course)) throw new IllegalArgumentException("Course is required");
            if (!mail && !sms) throw new IllegalArgumentException("At least one channel is required");
            if (mail && blank(email)) throw new IllegalArgumentException("Email is required when mail is enabled");
            if (sms && blank(phone)) throw new IllegalArgumentException("Phone is required when SMS is enabled");
            return new Reservation(this);
        }
    }
}
