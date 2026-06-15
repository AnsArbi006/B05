# B05 Pflichtnotizen

## Aufgabe 2.2 - Begründung für Mockito

Die Klasse `Order` ist noch nicht fertig implementiert.

Die Methoden

- `getBicycleType()`
- `getCustomer()`

werfen sonst eine `UnsupportedOperationException`.

Für die Tests von `Shop.accept(...)` brauche ich aber genau diese beiden Werte.

Deshalb verwende ich Mockito:

- Ich ersetze `Order` durch ein Mock-Objekt.
- Ich kann für `getBicycleType()` und `getCustomer()` gezielt Rückgabewerte festlegen.
- So kann ich `Shop.accept(...)` testen, ohne auf eine fertige Implementierung von `Order` angewiesen zu sein.

Dadurch teste ich hier wirklich nur die Logik von `Shop.accept(...)`.
