from dataclasses import dataclass


@dataclass(frozen=True)
class AppConfig:
    max_retries: int = 3
    email_enabled: bool = True
    sms_enabled: bool = True


def get_instance():
    # TODO 2a: ruaj të njëjtën instancë.
    return AppConfig()
