package lab;

public class RetryNotifierTest {
    public static void main(String[] args) {
        Reservation reservation = new Reservation("Student1", "Java Advanced", 9000);
        int[] attempts = {0};
        INotify succeedsOnThirdAttempt = r -> {
            if (r != reservation) throw new AssertionError("Rezervimi ndryshoi");
            if (++attempts[0] < 3) throw new TemporaryNotificationException("Provoni përsëri");
        };
        new RetryNotifier(succeedsOnThirdAttempt).send(reservation);
        if (attempts[0] != 3) throw new AssertionError("Duhet të ketë tri tentativa");

        attempts[0] = 0;
        TemporaryNotificationException failure = new TemporaryNotificationException("Dështim");
        try {
            new RetryNotifier(r -> {
                attempts[0]++;
                throw failure;
            }).send(reservation);
            throw new AssertionError("Gabimi duhet të përhapet");
        } catch (TemporaryNotificationException e) {
            if (e != failure || attempts[0] != 3) {
                throw new AssertionError("Gabimi i fundit duhet të përhapet pas tri tentativave");
            }
        }

        attempts[0] = 0;
        IllegalStateException permanentFailure = new IllegalStateException("Gabim i përhershëm");
        try {
            new RetryNotifier(r -> {
                attempts[0]++;
                throw permanentFailure;
            }).send(reservation);
            throw new AssertionError("Gabimi i përhershëm duhet të përhapet");
        } catch (IllegalStateException e) {
            if (e != permanentFailure || attempts[0] != 1) {
                throw new AssertionError("Gabimi i përhershëm nuk duhet të riprovohet");
            }
        }
    }
}
