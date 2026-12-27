package lab;

class Voucher implements IPayment {
    public boolean charge(int cents) {
        return cents > 0;
    }
}
