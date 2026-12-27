class PaymentService:
    def __init__(self, approved):
        self.approved = approved
        self.calls = 0

    def pay(self):
        self.calls += 1
        return self.approved
