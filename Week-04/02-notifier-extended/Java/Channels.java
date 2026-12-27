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
        boolean emailSent = false, smsSent = false;
        if (config.emailEnabled && r.mail) emailSent = attempt(email, r.email, r.course);
        if (config.smsEnabled && r.sms) smsSent = attempt(sms, r.phone, r.course);
        if (!emailSent && !smsSent) return "SAVED_UNSENT";
        if ((!r.mail || emailSent) && (!r.sms || smsSent)) return "CONFIRMED";
        return "PARTIAL";
    }
}
