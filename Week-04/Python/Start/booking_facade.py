from notifier import Notifier
from temporary_failure import TemporaryFailure


class BookingFacade:
    def __init__(self, notifier: Notifier):
        self.notifier = notifier
        self.bookings: list[str] = []

    def reserve(self, student: str) -> str:
        self.bookings.append(student)
        try:
            self.notifier.send(student, "Java Advanced")
            return "CONFIRMED"
        except TemporaryFailure:
            return "SAVED_UNSENT"

    def size(self) -> int:
        return len(self.bookings)
