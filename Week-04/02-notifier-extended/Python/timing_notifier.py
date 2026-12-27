from time import perf_counter_ns
from notifier import Notifier


class TimingNotifier(Notifier):
    def __init__(self, next_notifier):
        self.next = next_notifier
        self.nanos = []

    def send(self, to, msg):
        # TODO 5: mat edhe dështimet në nanosekonda.
        self.next.send(to, msg)
