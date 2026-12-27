public class SmsNotifier implements Notifier {
    public int delivered;
    public void send(String to, String msg) {
        if (to.isBlank()) throw new IllegalArgumentException();
        delivered++;
    }
}
