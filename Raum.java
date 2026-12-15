/**
 * Ein Raum des Bunkers. Records sind unveränderlich, darum stehen hier nur feste Daten.
 * nachbarn enthält die Indizes der Räume, die man von hier aus betreten kann.
 */
public record Raum(String name, String beschreibung, int[] nachbarn) {
}
