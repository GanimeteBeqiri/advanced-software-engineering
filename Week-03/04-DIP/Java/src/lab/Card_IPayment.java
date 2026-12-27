package lab;

import java.util.*;

class Card_IPayment implements IPayment {
    final List<Integer> charges = new ArrayList<>();

    @Override
    public boolean charge(int cents) {
        if (cents <= 0) return false;
        charges.add(cents);
        return true;
    }
}
