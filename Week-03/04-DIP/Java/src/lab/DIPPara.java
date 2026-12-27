package lab;

import java.util.*;

// Shembull i pavarur. Të dhënat jetojnë vetëm gjatë ekzekutimit.
public class DIPPara {

    static final Student Student1 = new Student("Student1", "STUDENT");

    static String euros(int cents) {
        return String.format(Locale.ROOT, "%d,%02d €", cents / 100, cents % 100);
    }

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    static Pricing configure() {
        Pricing p = new Pricing();
        p.register("STUDENT", c -> (int)(c * 90L / 100));
        p.register("PROFESSOR", c -> (int)(c * 80L / 100));
        p.register("ALUMNI", c -> (int)(c * 85L / 100));
        return p;
    }

    static ReservationService createService(IPayment payment,
                                            IStorage store,
                                            INotify notifier,
                                            Course course) {
        return new ReservationService(course, new Seats(), configure(),
                                      payment, store, notifier);
    }

    static String studentScreen(Booking access) {
        return access.reserve(Student1);
    }

    static int adminScreen(Administration access) {
        return access.count();
    }

    public static void main(String[] args) {
        Course course = new Course();
        Card_IPayment card = new Card_IPayment();
        MemoryStore_IStorage store = new MemoryStore_IStorage();
        smsNotifier_INotify sms = new smsNotifier_INotify();
        ReservationService service =
            createService(card, store, sms, course);
        List<Reservation> rows = store.rows;
        List<String> messages = sms.messages;
        List<Integer> charges = card.charges;

        System.out.println("Java Advanced   100,00 €   1 vend i lirë");
        String first = studentScreen(service);
        check(first.equals("CONFIRMED"), "Rezervimi i Student1");
        System.out.println(first + "   " + messages.get(0));
        String second = service.reserve(new Student("Student2", "STANDARD"));
        System.out.println("Student2   " + second + "   vende të lira " + course.seats);
        check(second.equals("FULL") && course.seats == 0, "Kapaciteti");
        check(charges.equals(List.of(9000)), "Duhet vetëm një pagesë prej 90 €");
        check(rows.equals(List.of(new Reservation("Student1", "Java Advanced", 9000))), "Ruajtja");
        check(messages.equals(List.of("Student1, Java Advanced u konfirmua për 90,00 €")), "SMS");

        Course declinedCourse = new Course();
        MemoryStore_IStorage declinedStore = new MemoryStore_IStorage();
        smsNotifier_INotify declinedSms = new smsNotifier_INotify();
        ReservationService declinedService = createService(
            cents -> {
                check(cents > 0, "Pagesa e refuzuar duhet të ketë shumë pozitive");
                return false;
            },
            declinedStore,
            declinedSms,
            declinedCourse);

        String declined = declinedService.reserve(
            new Student("StudentDeclined", "STUDENT"));
        check(declined.equals("DECLINED"), "Pagesa e vlefshme u refuzua");
        check(declinedCourse.seats == 1, "Njoftimi i refuzimit nuk rezervon vend");
        check(declinedStore.count() == 0, "Njoftimi i refuzimit nuk ruhet");
        check(declinedSms.messages.isEmpty(),
              "Njoftimi i refuzimit nuk dërgohet");
    }
}
