# B05 Pflichtnotizen

## Aufgabe 1.1 - Vergleich mit Blatt 04

- Der ANTLR-Ansatz arbeitet mit echten Tokens aus dem `MiniJavaLexer`, nicht direkt mit regulären Ausdrücken oder eigener Zeichenanalyse.
- Dadurch werden Kommentare, Literale, Keywords und Annotationen näher an der Sprachstruktur erkannt.
- Ein beobachtbarer Unterschied zu Blatt 04 ist, dass Annotationen hier gezielt als `@` plus folgendes `IDENTIFIER` markiert werden können.
- Konflikte zwischen Bereichen entstehen in dieser Lösung nicht sinnvoll, weil nur getrennte Tokenbereiche gesammelt werden. Deshalb reichen `normalize(...)` und `resolveConflicts(...)` aus der Oberklasse.
- Im Aufwand ist Regex am schnellsten zu beginnen, Scanning braucht mehr Fallunterscheidungen, und ANTLR braucht zuerst Lexer-/Token-Verständnis, ist danach aber sprachbezogener.

## Aufgabe 1.2 - Demonstration

- Start über `--pretty-print`
- Eingabe der Leerzeichen pro Einrückstufe über die Konsole
- Ausgabe des neu formatierten Programms auf der Konsole
- Verwendetes Demo-Beispiel: einfache Klasse mit Feld und Methode, `if`/`else`, `while` und verschachteltem Block
- Beobachtung: Die Struktur wird sauber mit Einrückung und Zeilenumbrüchen neu ausgegeben, aber Kommentare und ursprüngliche Whitespaces fehlen.
- Grund: Der Pretty Printer arbeitet auf dem Parse-Tree und erzeugt die Struktur neu, statt den ursprünglichen Rohtext zu kopieren.
