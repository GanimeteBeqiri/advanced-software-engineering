from temporary_failure import TemporaryFailure


class Channels:
    def __init__(self, email, sms, config):
        self.email = email
        self.sms = sms
        self.config = config

    def attempt(self, notifier, to, msg):
        try:
            notifier.send(to, msg)
            return True
        except TemporaryFailure:
            return False

    def send(self, r):
        # TODO 6: trajto kanalet veçmas.
        return "TODO"
