# Design Patterns | Java 17+     
    javac -encoding UTF-8 -d out *.java
    java -cp out Lab

Simulimi punon në një thread, pa email real. Çdo skenar krijon objekte të reja.
A = Metrics(Retry(Email)), B = Retry(Metrics(Email)).
Numëro çdo hyrje në MetricsNotifier.send dhe vetëm kthimet normale si suksese.
Ndrysho RetryNotifier.send që të provojë maksimumi dy herë vetëm për TemporaryFailure.
Mos ndrysho Lab.java ose BookingFacade. Parashiko dhe krahaso A/B për 0, 1, 2 dështime.
Në Start dhe Bashke pritet AssertionError derisa të përfundosh detyrat. Synimi është 0/13 dështime.
Dorëzo kodin, tabelën me gjashtë rreshta dhe shpjegimin pse rezervimi ruhet vetëm një herë.
