from notifier import Notifier


class SmsNotifier(Notifier):
    def __init__(self):
        self.delivered = 0

    def send(self, to, msg):
        if not to.strip():
            raise ValueError()
        self.delivered += 1
