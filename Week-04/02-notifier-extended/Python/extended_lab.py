import sys
from app_config import get_instance
from reservation import Builder
from booking_facade import BookingFacade
from channels import Channels
from course_service import CourseService
from payment_service import PaymentService
from email_notifier import EmailNotifier
from sms_notifier import SmsNotifier
from retry_notifier import RetryNotifier
from timing_notifier import TimingNotifier
from logging_notifier import LoggingNotifier
from temporary_failure import TemporaryFailure

TITLE = "Java Advanced"
errors = tests = 0


def test(name, ok):
    global errors, tests
    tests += 1
    print(("OK   " if ok else "FAIL ") + name)
    if not ok:
        errors += 1


def invalid(builder):
    try:
        builder.build()
        return False
    except ValueError:
        return True


def request(student):
    return Builder(student, TITLE).email("student@example.org").email_enabled(True)


if __name__ == "__main__":
    cfg = get_instance()
    test("B1", invalid(request(" ")))
    test("B2", invalid(Builder("Student1", "").email("a@example.org").email_enabled(True)))
    test("B3", invalid(Builder("Student1", TITLE)))
    test("B4", invalid(request("Student1").sms_enabled(True)))
    test("B5", invalid(request("Student1").email("")))
    b = request("Student1").priority(True)
    r = b.build()
    b.priority(False)
    test("B6", r.priority and not b.build().priority)
    test("S1", cfg is get_instance())

    for i in range(5):
        email = EmailNotifier(i)
        ok = True
        try:
            RetryNotifier(email, cfg).send("Student1", TITLE)
        except TemporaryFailure:
            ok = False
        test(f"R{i}", email.attempts == min(i + 1, 4)
             and ok == (i < 4) and email.delivered == int(ok))

    log = LoggingNotifier(EmailNotifier(1))
    RetryNotifier(log, cfg).send("Student1", TITLE)
    test("L1", log.logs == ["START", "FAILED", "START", "SUCCESS"])
    outer = LoggingNotifier(RetryNotifier(EmailNotifier(1), cfg))
    outer.send("Student1", TITLE)
    test("L2", outer.logs == ["START", "SUCCESS"])

    course = CourseService(TITLE, 1)
    pay = PaymentService(True)
    mail = EmailNotifier(0)
    app = BookingFacade(mail, course, pay)
    test("F1", app.reserve(r) == "CONFIRMED" and course.seats == 0
         and app.size() == 1 and mail.delivered == 1)
    test("F2", app.reserve(r) == "ALREADY_BOOKED" and pay.calls == 1)
    test("F3", app.reserve("Student2") == "FULL" and pay.calls == 1
         and mail.attempts == 1 and app.size() == 1)
    c2 = CourseService(TITLE, 1)
    denied = BookingFacade(mail, c2, PaymentService(False))
    test("F4", denied.reserve(r) == "PAYMENT_DECLINED" and c2.seats == 1
         and denied.size() == 0 and mail.attempts == 1)
    failed = BookingFacade(RetryNotifier(EmailNotifier(4), cfg))
    test("F5", failed.reserve(r) == "SAVED_UNSENT" and failed.size() == 1)

    if "extra" in sys.argv[1:]:
        t = TimingNotifier(EmailNotifier(1))
        RetryNotifier(t, cfg).send("Student1", TITLE)
        test("T1", len(t.nanos) == 2)
        u = TimingNotifier(RetryNotifier(EmailNotifier(1), cfg))
        u.send("Student1", TITLE)
        test("T2", len(u.nanos) == 1)
        sms = SmsNotifier()
        both = request("Student1").sms_enabled(True).phone("000").build()
        channels = Channels(RetryNotifier(EmailNotifier(4), cfg), sms, cfg)
        multi = BookingFacade(None, channels=channels)
        test("M1", multi.reserve(both) == "PARTIAL"
             and sms.delivered == 1 and multi.size() == 1)
        good = Channels(EmailNotifier(0), sms, cfg)
        test("M2", good.send(both) == "CONFIRMED" and sms.delivered == 2)

    print(f"FAIL = {errors} / {tests}")
    raise SystemExit(1 if errors else 0)
