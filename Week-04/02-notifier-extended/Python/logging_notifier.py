from notifier import Notifier


class LoggingNotifier(Notifier):
    def __init__(self, next_notifier):
        self.next = next_notifier
        self.logs = []

    def send(self, to, msg):
        # TODO 3: regjistro START dhe rezultatin, përcill gabimin.
        self.next.send(to, msg)
