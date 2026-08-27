# 🃏 Blackjack (Java)

Ein einfaches Konsolen-Blackjack, komplett in Java geschrieben. Du spielst gegen den Computer (Dealer) und versuchst, mit deinen Karten möglichst nah an **21** zu kommen, ohne dich zu überkaufen.

Das Projekt basiert auf der klassischen Blackjack-Übungsaufgabe (ursprünglich als Python-Projekt gedacht) und wurde von mir eigenständig in Java umgesetzt.

---

## 🎯 Spielregeln (House Rules)

- Das Deck ist **unendlich groß** – Karten werden beim Ziehen nicht entfernt.
- Es gibt **keine Joker**.
- **Bube / Dame / König** zählen jeweils **10**.
- Das **Ass** zählt **11** oder **1**.
- Verwendetes Kartenwerte-Array: `{11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10}`
- Alle Karten haben die gleiche Ziehwahrscheinlichkeit.
- Der **Computer ist der Dealer**.

---

## ✨ Features

- Zufälliges Ziehen von Karten für Spieler und Dealer
- Automatische Score-Berechnung nach jedem Zug
- Erkennung von **Blackjack** (Ass + 10 als erste zwei Karten)
- Sonderbehandlung bei **zwei Assen** (zweites Ass wird als 1 gewertet)
- Dealer zieht automatisch weiter, solange sein Score **unter 17** liegt
- Gewinn-/Verlust-/Unentschieden-Auswertung am Spielende
- **Neustart** möglich: nach jeder Runde kann eine neue gestartet werden (`y/n`)
- Deutsche Konsolenausgaben

---

## 🛠️ Voraussetzungen

- **Java JDK 17 oder neuer** (das Programm nutzt `Random.nextInt(0, 13)`, das ab Java 17 verfügbar ist)

Java-Version prüfen:

```bash
java -version
```

---

## ▶️ Kompilieren & Starten

```bash
# Datei kompilieren
javac Blackjackgame.java

# Spiel starten
java Blackjackgame
```

---

## 🎮 Beispielablauf

```
Dealer hat die Karten: [11] und die Augenzahl: 11
Du hast die Karten: [6, 9] und die Augenzahl: 15
Möchtest du eine weitere Karte? (y/n)
y
Dealer hat die Karten: [11] und die Augenzahl: 11
Du hast die Karten: [4, 6, 9] und die Augenzahl: 19
Möchtest du eine weitere Karte? (y/n)
n
Du hast keine weitere Karte genommen.
Dealer zieht eine Karte!
...
Du hast gewonnen!
nochmal ? y/n
n
Du hast dich entschieden aufzuhören.
Danke fürs Spielen!
```

Während des Spiels wirst du gefragt, ob du eine weitere Karte möchtest:
- **`y`** → du ziehst eine weitere Karte
- **`n`** → du beendest deinen Zug, danach spielt der Dealer

Nach jeder Runde kannst du entscheiden, ob du noch einmal spielen möchtest.

---

## 🧩 Aufbau des Codes

Das Programm ist in mehrere Methoden aufgeteilt:

| Methode | Aufgabe |
|---|---|
| `main()` | Steuert den Spielablauf (Karten austeilen, Runden-Loop, Auswertung, Neustart) |
| `getcardDealer()` / `getcardPlayer()` | Liefern einen zufälligen Karten-Index (0–12) |
| `getcardvalureDealer()` / `getcardvalurePlayer()` | Wandeln den Index in den tatsächlichen Kartenwert um |
| `DealerscoreCal()` / `PlayerscoreCal()` | Summieren die Kartenwerte einer Hand zum Score |

Der Spielverlauf wird über eine `do-while`-Schleife gesteuert, in der nach jedem Zug auf Blackjack, Überkauf und Gewinnbedingungen geprüft wird.

---

## 🚧 Bekannte Einschränkungen / To-do

Dieses Projekt ist ein Lernprojekt – ein paar Punkte sind noch offen:

- Die **Doppel-Ass-Behandlung** gibt den korrigierten Score bisher nur aus, speichert ihn aber noch nicht dauerhaft (im Code als „vorläufige Lösung“ markiert).
- Beim **Neustart** werden die Karten-Listen zwar geleert, aber es werden noch keine neuen Karten ausgeteilt, bevor die Runde erneut geprüft wird – hier lohnt sich ein genauer Blick, damit eine neue Runde zuverlässig startet.
- Die Reihenfolge einiger Vergleichs-Bedingungen am Spielende könnte noch präzisiert werden (z. B. Überkauf-Prüfung des Spielers).
- `getcardDealer()` und `getcardPlayer()` sind identisch und könnten zu einer Methode zusammengefasst werden.

---

## 📚 Hintergrund

Die Aufgabenstellung stammt aus einem bekannten Programmier-Kurs (ursprünglich für Python). Die komplette Logik wurde hier eigenständig in **Java** neu entwickelt.

---

## 📄 Lizenz

Frei zur Nutzung für Lern- und Übungszwecke. Bei Bedarf kannst du hier eine Lizenz deiner Wahl (z. B. MIT) ergänzen.
