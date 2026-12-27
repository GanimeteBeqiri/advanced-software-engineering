# DIP · PARA · Java Advanced

Hapni terminalin në dosjen e gjuhës që zgjidhni.

| Dosja | Mjedisi | Ekzekutimi |
|---|---|---|
| Java | JDK 21 | `javac -encoding UTF-8 -d out "@sources.txt"` pastaj `java -cp out lab.DIPPara` |
| CSharp | .NET SDK 8 | `dotnet run` |
| Python | Python 3.10+ | `python main.py` ose `python3 main.py` |

Në Java shtoni në sources.txt skedarët e rinj dhe hiqni emrat e skedarëve të fshirë. Në C# dhe Python nisni nga Program.cs dhe main.py. Hyrja Java është src/lab/DIPPara.java.

Student1 paguan 9 000 centë për vendin e fundit. Student2 merr FULL. Pagesat dhe njoftimet simulohen në memorie.

Në versionin fillestar, shërbimi krijon vetë ofruesit. Identifikoni çfarë e pengon simulimin e një refuzimi për një pagesë të vlefshme.

Në zgjidhjen Java, `Card_IPayment` implementon `IPayment`, `MemoryStore_IStorage`
implementon `IStorage` dhe `smsNotifier_INotify` implementon `INotify`. Këto injektohen në
`ReservationService`, ndaj pagesa mund të zëvendësohet për të testuar refuzimin.
`EmailNotifier` është një alternativë që simulon njoftimin me email në memorie;
ai nuk dërgon email të vërtetë.
`new RetryNotifier(new EmailNotifier())` riprovon menjëherë deri në tri tentativa
kur njoftuesi hedh `TemporaryNotificationException`. Pas tentativës së fundit,
gabimi përhapet; gabimet e tjera nuk riprovohen. Përdoreni vetëm kur dërgimi
mund të riprovohet pa shkaktuar njoftime të dyfishta.

`Reservation.builder(student, course, cents)` përdor 30 minuta si parazgjedhje;
`durationMinutes(n)` pranon vetëm vlera pozitive kur thirret `build()`.
Për testin e Builder-it nga dosja Java:
`javac -encoding UTF-8 -cp out -d out test/lab/ReservationBuilderTest.java`
dhe `java -cp out lab.ReservationBuilderTest`, pasi të jetë kompajluar projekti.
