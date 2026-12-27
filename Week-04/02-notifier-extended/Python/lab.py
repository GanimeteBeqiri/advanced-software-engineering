from booking_facade import BookingFacade
from email_notifier import EmailNotifier
from metrics_notifier import MetricsNotifier
from retry_notifier import RetryNotifier

errors = 0


def check(ok: bool, label: str):
    global errors
    print(("OK   " if ok else "FAIL ") + label)
    if not ok:
        errors += 1


def run(failures: int, outside: bool):
    email = EmailNotifier(failures)
    if outside:
        metrics = MetricsNotifier(RetryNotifier(email))
        chain = metrics
    else:
        metrics = MetricsNotifier(email)
        chain = RetryNotifier(metrics)

    app = BookingFacade(chain)
    status = app.reserve("Student1")
    variant = "A" if outside else "B"
    print(f"{variant} failures={failures} calls={metrics.calls} "
          f"successes={metrics.successes} attempts={email.attempts} "
          f"saved={app.size()} {status}")
    expected = 1 if failures == 0 else 2
    success = 1 if failures < 2 else 0
    check(app.size() == 1 and email.attempts == expected
          and email.delivered == success
          and status == ("CONFIRMED" if success else "SAVED_UNSENT"),
          "rezervimi dhe dërgimi")
    check(metrics.calls == (1 if outside else expected)
          and metrics.successes == success, "matjet")


if __name__ == "__main__":
    for n in range(3):
        run(n, True)
        run(n, False)

    email = EmailNotifier(0)
    try:
        RetryNotifier(email).send("", "test")
    except ValueError:
        check(email.attempts == 1, "gabimi i përhershëm")
    else:
        check(False, "duhet përjashtim")

    print(f"FAIL = {errors} / 13")
    raise SystemExit(1 if errors else 0)
