package lab;

import static lab.DIPPara.configure;

class ReservationService implements Booking, Administration {
    final Course course;
    final Seats seats;
    final Pricing pricing;
    final IStorage store;
    final INotify notifier;
    final IPayment payment;

    ReservationService(Course course, Seats seats, Pricing pricing,
                       IPayment payment, IStorage store,
                       INotify notifier) {
        this.course = course;
        this.seats = seats;
        this.pricing = pricing;
        this.payment = payment;
        this.store = store;
        this.notifier = notifier;
    }

    public String reserve(Student s) {
        if (!seats.available(course)) return "FULL";
        int total = pricing.price(s.plan(), course.fee);
        if (!payment.charge(total)) return "DECLINED";

        Reservation r = new Reservation(s.name(), course.title, total);
        seats.take(course);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }

    public void addSeats(int number) {
        if (number <= 0) throw new IllegalArgumentException("Kapacitet i pavlefshëm");
        course.seats += number;
    }

    public int count() { return store.count(); }

}
