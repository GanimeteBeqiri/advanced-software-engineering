package lab;

import java.util.List;

public class EmailNotifierTest {
    public static void main(String[] args) {
        EmailNotifier email = new EmailNotifier();
        ReservationService service = DIPPara.createService(
            new Card_IPayment(), new MemoryStore_IStorage(), email, new Course());

        if (!service.reserve(new Student("Student1", "STUDENT")).equals("CONFIRMED")) {
            throw new AssertionError("Rezervimi duhet të konfirmohet");
        }
        if (!email.messages.equals(List.of("Student1, Java Advanced u konfirmua për 90,00 €"))) {
            throw new AssertionError("Email-i duhet të përmbajë detajet e rezervimit");
        }
    }
}
