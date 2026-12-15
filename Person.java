/**
 * Feste Daten einer Person. Alles, was sich im Spiel ändert (lebt, Aufenthaltsort),
 * steht als Array in Spiel.java – mit demselben Index wie hier.
 */
public record Person(String name, String beschreibung, int ruhepuls) {
}
