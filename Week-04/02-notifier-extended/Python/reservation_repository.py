class ReservationRepository:
    def __init__(self):
        self.rows = []

    def contains(self, r):
        return any(x.student == r.student and x.course == r.course for x in self.rows)

    def save(self, r):
        self.rows.append(r)

    def size(self):
        return len(self.rows)
