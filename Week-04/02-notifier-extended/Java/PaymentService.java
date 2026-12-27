public class PaymentService {
    private final boolean approved;
    public int calls;
    public PaymentService(boolean ok) { approved = ok; }
    public boolean pay() { calls++; return approved; }
}
