package lab;

public class ReservationBuilderTest {
    public static void main(String[] args) {
        Reservation defaultReservation = Reservation.builder("Student1", "Java Advanced", 9000).build();
        if (defaultReservation.durationMinutes() != 30) {
            throw new AssertionError("Kohëzgjatja parazgjedhje duhet të jetë 30 minuta");
        }
        Reservation reservation = Reservation.builder("Student1", "Java Advanced", 9000)
            .durationMinutes(45).build();
        if (reservation.durationMinutes() != 45 || !reservation.student().equals("Student1")
                || !reservation.course().equals("Java Advanced") || reservation.cents() != 9000) {
            throw new AssertionError("Rezervimi duhet të ruajë vlerat e dhëna");
        }
        if (new Reservation("Student1", "Java Advanced", 9000).durationMinutes() != 30) {
            throw new AssertionError("Konstruktori ekzistues duhet të përdorë 30 minuta");
        }

        for (int invalidDuration : new int[] {0, -1}) {
            try {
                Reservation.builder("Student1", "Java Advanced", 9000)
                    .durationMinutes(invalidDuration).build();
                throw new AssertionError("Kohëzgjatja jo pozitive duhet të refuzohet");
            } catch (IllegalArgumentException expected) {
                // Expected validation failure.
            }
        }
    }
}
