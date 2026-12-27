class CourseService:
    def __init__(self, title, seats):
        self.title = title
        self.seats = seats

    def available(self):
        return self.seats > 0

    def take(self):
        self.seats -= 1
