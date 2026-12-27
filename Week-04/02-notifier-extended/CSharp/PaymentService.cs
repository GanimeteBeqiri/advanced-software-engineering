public sealed class PaymentService
{
    private readonly bool approved;
    public int Calls { get; private set; }
    public PaymentService(bool ok) => approved = ok;
    public bool Pay() { Calls++; return approved; }
}
