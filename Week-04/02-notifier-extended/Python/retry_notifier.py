from notifier import Notifier
from temporary_failure import TemporaryFailure


class RetryNotifier(Notifier):
    def __init__(self, next_notifier, config=None):
        self.next = next_notifier
        self.limit = 1 if config is None else config.max_retries

    def send(self, to, msg):
        # TODO 2b: përgjithëso riprovimin duke përdorur self.limit.
        try:
            self.next.send(to, msg)
        except TemporaryFailure:
            self.next.send(to, msg)
