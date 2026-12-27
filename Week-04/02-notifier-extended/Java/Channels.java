public class Channels {
    private final Notifier email, sms;
    private final AppConfig config;

    public Channels(Notifier e, Notifier s, AppConfig c) {
        email = e;
        sms = s;
        config = c;
    }

    private boolean attempt(Notifier n, String to, String msg) {
        try {
            n.send(to, msg);
            return true;
        } catch (TemporaryFailure e) {
            return false;
        }
    }

    public String send(Reservation r) {
        // TODO 6: trajto secilin kanal veçmas.
        return "TODO";
    }
}
