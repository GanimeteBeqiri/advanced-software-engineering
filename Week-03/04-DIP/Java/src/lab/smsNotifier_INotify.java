package lab;

import java.util.ArrayList;
import java.util.List;

import static lab.DIPPara.euros;

public class smsNotifier_INotify implements INotify {
    public final List<String> messages = new ArrayList<>();

    @Override
    public void send(Reservation reservation) {
        messages.add(reservation.student() + ", " + reservation.course()
            + " u konfirmua për " + euros(reservation.cents()));
    }
}
