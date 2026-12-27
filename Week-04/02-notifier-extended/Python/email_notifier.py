from notifier import Notifier
from temporary_failure import TemporaryFailure


class EmailNotifier(Notifier):
    def __init__(self, failures: int):
        self.failures = failures
        self.attempts = 0
        self.delivered = 0

    def send(self, to: str, msg: str) -> None:
        self.attempts += 1
        if not to.strip():
            raise ValueError("Adresa është e zbrazët")
        if self.attempts <= self.failures:
            raise TemporaryFailure()
        self.delivered += 1
