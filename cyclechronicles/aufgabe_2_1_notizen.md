# B05 Aufgabe 2.1

## Äquivalenzklassen

### Ungültige Klassen

1. Auftrag mit Fahrradtyp `GRAVEL`
   - erwartetes Ergebnis: `false`

2. Auftrag mit Fahrradtyp `EBIKE`
   - erwartetes Ergebnis: `false`

3. Auftrag mit erlaubtem Fahrradtyp, aber Kunde hat bereits einen offenen Auftrag
   - erwartetes Ergebnis: `false`

4. Auftrag mit erlaubtem Fahrradtyp und neuem Kunden, aber es gibt bereits 5 offene Aufträge
   - erwartetes Ergebnis: `false`

### Gültige Klasse

5. Auftrag mit erlaubtem Fahrradtyp, neuem Kunden und weniger als 5 offenen Aufträgen
   - erwartetes Ergebnis: `true`

## Grenzwertanalyse

Grenzwert: Anzahl offener Aufträge

- bei 4 offenen Aufträgen: neuer Auftrag wird noch angenommen
- bei 5 offenen Aufträgen: neuer Auftrag wird abgelehnt

## Konkrete Testfälle

1. `GRAVEL`, neuer Kunde, 0 offene Aufträge
   - erwartet: `false`

2. `EBIKE`, neuer Kunde, 0 offene Aufträge
   - erwartet: `false`

3. erlaubter Fahrradtyp, neuer Kunde, 0 offene Aufträge
   - erwartet: `true`

4. erlaubter Fahrradtyp, Kunde hat schon offenen Auftrag, mindestens 1 offener Auftrag
   - erwartet: `false`

5. erlaubter Fahrradtyp, neuer Kunde, genau 4 offene Aufträge
   - erwartet: `true`

6. erlaubter Fahrradtyp, neuer Kunde, genau 5 offene Aufträge
   - erwartet: `false`
