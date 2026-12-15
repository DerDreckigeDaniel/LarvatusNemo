# Bedienungsanleitung – Larvatus Nemo

**Autor:** Daniel Redl
**Stand:** Version 1.0 (spielbarer Kern)

## Starten

### In IntelliJ
1. Projektordner öffnen.
2. `Main.java` öffnen.
3. Auf den grünen Pfeil neben `public static void main` klicken.
4. Das Spiel läuft unten in der Konsole. Dort werden auch die Eingaben gemacht.

### Im Terminal
```
javac -encoding UTF-8 -d out *.java
java -cp out Main
```

## Steuerung

Das Spiel wird nur über **Zahlen** gesteuert: Zahl eintippen und mit **Enter** bestätigen.
Ungültige Eingaben werden abgefangen, das Spiel fragt dann noch einmal.

## Hauptmenü

| Eingabe | Was passiert |
|---|---|
| `1` | Neues Spiel starten |
| `2` | Anleitung anzeigen |
| `3` | Programm beenden |

## Spielablauf

Nach dem Intro beginnt **Tag 1**. Jeder Tag läuft gleich ab:

### Tag – 5 Aktionen
Du startest im Gemeinschaftsraum. Angezeigt werden der Raum und wer gerade dort ist.

| Eingabe | Aktion | Kostet |
|---|---|---|
| `1` | **Raum wechseln** – Liste der angrenzenden Räume | 1 Aktion |
| `2` | **Mit jemandem sprechen** – Person im Raum wählen | 1 Aktion |
| `3` | **Jemanden untersuchen** – Puls und Temperatur messen (erst ab Tag 2) | 1 Aktion |
| `4` | **Raum durchsuchen** | 1 Aktion |
| `5` | **Tag beenden** | – |

In jedem Untermenü führt die letzte Nummer **„Zurück“**, ohne eine Aktion zu verbrauchen.

### Abend (ab Tag 2)
Alle Lebenden werden aufgelistet. Du kannst eine Person töten oder mit `0` niemanden.

### Nacht
Der Nachahmer tötet. Am Morgen erfährst du, wer gestorben ist und wo die Leiche gefunden wurde.
Hast du das nächste Opfer schon selbst getötet, stirbt in dieser Nacht niemand.

## Enden

| Ende | Bedingung |
|---|---|
| **Gutes Ende** | Du tötest den Nachahmer, ohne vorher einen Unschuldigen getötet zu haben. |
| **Neutrales Ende** | Du tötest den Nachahmer, hast aber vorher Unschuldige getötet. |
| **Schlechtes Ende** | Neben dem Nachahmer lebt höchstens noch ein Mensch. |

Am Ende zeigt eine **Bilanz**, wen du getötet hast und was diese Person wirklich war.

## Tipps
- Sprich mit allen. Die Aussagen ändern sich im Lauf der Tage.
- Vergleiche die Vitalwerte über mehrere Tage.
- Durchsuche den Gemeinschaftsraum.
