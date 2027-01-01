# PingBooster — Fabric 1.21.4

## Co robi ta wersja
- `L` włącza/wyłącza lokalny tryb testowy.
- Wartość testowa przechodzi co sekundę: 50, 100, 150 ... 500 ms, po czym wraca do 50 ms.
- Zmiana jest lokalna i nie wpływa na pakiety, serwer ani innych graczy.

## Budowanie
Wymagane: Java 21 i Gradle.
W katalogu projektu uruchom:
```bash
gradle build
```
Gotowy JAR znajdziesz w `build/libs/`.

## Ważne
To jest bezpieczny szkielet testowy — nie wprowadza rzeczywistego opóźnienia sieciowego.
Nie jest to narzędzie do manipulowania połączeniem na publicznych serwerach.
