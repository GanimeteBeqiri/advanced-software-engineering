package lab;

import java.util.Objects;

public class RetryNotifier implements INotify {
    private final INotify delegate;

    public RetryNotifier(INotify delegate) {
        this.delegate = Objects.requireNonNull(delegate, "delegate");
    }

    @Override
    public void send(Reservation reservation) {
        for (int attempt = 1; attempt < 3; attempt++) {
            try {
                delegate.send(reservation);
                return;
            } catch (TemporaryNotificationException e) {
                // Retry a temporary failure.
            }
        }
        delegate.send(reservation);
    }
}
