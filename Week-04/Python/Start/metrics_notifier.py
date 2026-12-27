from notifier import Notifier


class MetricsNotifier(Notifier):
    def __init__(self, next_notifier: Notifier):
        self.next = next_notifier
        self.calls = 0
        self.successes = 0

    def send(self, to: str, msg: str) -> None:
        # TODO 1. Numëro thirrjet dhe sukseset.
        self.next.send(to, msg)
