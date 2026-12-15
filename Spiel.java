import java.util.Random;
import java.util.Scanner;

/**
 * Die eigentliche Spiellogik von Larvatus Nemo:
 * Tagesablauf mit Aktionsmenü, Räume, Gespräche, Untersuchungen,
 * Abendentscheidung, Nacht und die drei Enden.
 *
 * Wichtig: Der Index einer Person ist in ALLEN Arrays gleich
 * (0 = Johan, 1 = Nora, ... 7 = Anna).
 */
public class Spiel {

    // ---------- Konstanten ----------

    static final int PERSON_JOHAN = 0;   // der Nachahmer
    static final int ANZAHL_PERSONEN = 8;

    static final int RAUM_GEMEINSCHAFT = 1;
    static final int RAUM_NOTSCHACHT = 9;

    static final int AKTIONEN_PRO_TAG = 5;

    // Feste Reihenfolge der Opfer (Personen-Indizes): Marvin, Daria, Pablo, Vincent, Tobias, Nora
    static final int[] OPFER_REIHENFOLGE = {6, 3, 5, 2, 4, 1};

    // ---------- Feste Daten ----------

    static final Person[] PERSONEN = {
            new Person("Johan", "ruhig, warm, ein natürlicher Vermittler", 72),
            new Person("Nora", "offen, herzlich, hält die Gruppe zusammen", 80),
            new Person("Vincent", "wortkarg, beobachtet alle, bleibt für sich", 64),
            new Person("Daria", "still, wirkt seltsam leer", 76),
            new Person("Tobias", "nervös, redet schnell und viel", 88),
            new Person("Pablo", "laut, misstrauisch, beschuldigt jeden", 92),
            new Person("Marvin", "rational, analytisch, will helfen", 70),
            new Person("Anna", "jung, ängstlich, weicht Johan nicht von der Seite", 96)
    };

    static final Raum[] RAEUME = {
            new Raum("Eingangsschleuse", "Schwere Stahltür. Draußen ist es still – zu still.", new int[]{1}),
            new Raum("Gemeinschaftsraum", "Ein Tisch, zu viele Stühle, eine flackernde Lampe. Auf dem Regal liegen ein paar alte Bücher.", new int[]{0, 2, 3, 4, 6, 8}),
            new Raum("Krankenstation", "Deine Instrumente, sauber aufgereiht. Es riecht nach Desinfektionsmittel.", new int[]{1}),
            new Raum("Schlafsaal", "Acht Pritschen. Niemand schläft hier wirklich.", new int[]{1, 5}),
            new Raum("Küche & Vorratslager", "Konserven, Wasserkanister, eine Liste mit Rationen.", new int[]{1}),
            new Raum("Sanitärraum", "Ein Spiegel mit einem Sprung quer durch die Mitte.", new int[]{3}),
            new Raum("Technikraum", "Der Generator brummt gleichmäßig. Eine Luke führt nach unten.", new int[]{1, 7, 9}),
            new Raum("Funkraum", "Das Funkgerät rauscht. Manchmal glaubst du, Stimmen zu hören.", new int[]{6}),
            new Raum("Dein privater Raum", "Dein Feldbett, deine alte Uniform, ein Schloss an der Tür.", new int[]{1}),
            new Raum("Notschacht", "", new int[]{6})
    };

    // Räume, in denen sich die anderen tagsüber aufhalten
    static final int[] AUFENTHALTSORTE = {1, 2, 3, 4, 5, 6, 7};

    // ---------- Veränderlicher Spielzustand ----------

    static boolean[] lebt;
    static boolean[] vomSpielerGetoetet;
    static int[] aufenthalt;
    static int naechstesOpfer;
    static int tag;
    static int aktionen;
    static int aktuellerRaum;
    static boolean spielVorbei;
    static Random zufall = new Random();

    /**
     * Startet ein komplettes Spiel: Intro, dann Tag für Tag, bis ein Ende erreicht ist.
     */
    static void starte(Scanner sc) {
        initialisiere();
        System.out.println(Texte.INTRO);
        warteAufEnter(sc);

        while (!spielVorbei) {
            spieleTag(sc);
            if (spielVorbei) break;

            if (tag >= 2) {
                abend(sc);
                if (spielVorbei) break;
            }

            nacht();
            if (spielVorbei) break;

            tag++;
        }
    }

    static void initialisiere() {
        lebt = new boolean[ANZAHL_PERSONEN];
        vomSpielerGetoetet = new boolean[ANZAHL_PERSONEN];
        aufenthalt = new int[ANZAHL_PERSONEN];
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            lebt[i] = true;
        }
        naechstesOpfer = 0;
        tag = 1;
        aktuellerRaum = RAUM_GEMEINSCHAFT;
        spielVorbei = false;
    }

    // ================= TAG =================

    static void spieleTag(Scanner sc) {
        verteilePersonen();
        aktionen = AKTIONEN_PRO_TAG;

        System.out.println("\n========== TAG " + tag + " ==========");
        if (tag == 1) {
            System.out.println("Der erste Morgen im Bunker. Die Stimmung ist angespannt, aber ruhig.");
            System.out.println("Man lernt sich kennen. Niemand ahnt etwas.");
        }

        while (aktionen > 0) {
            zeigeRaum();
            System.out.println("\nNoch " + aktionen + " Aktion(en) heute.");
            System.out.println("1) Raum wechseln");
            System.out.println("2) Mit jemandem sprechen");
            System.out.println("3) Jemanden untersuchen");
            System.out.println("4) Raum durchsuchen");
            System.out.println("5) Tag beenden");

            int wahl = Main.leseZahl(sc, "Auswahl: ", 1, 5);
            switch (wahl) {
                case 1:
                    raumWechseln(sc);
                    break;
                case 2:
                    sprechen(sc);
                    break;
                case 3:
                    untersuchen(sc);
                    break;
                case 4:
                    durchsuchen();
                    break;
                case 5:
                    aktionen = 0;
                    break;
            }
        }
    }

    /** Verteilt die Lebenden auf die Räume – jeden Tag anders. */
    static void verteilePersonen() {
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            aufenthalt[i] = AUFENTHALTSORTE[(i + tag * 3) % AUFENTHALTSORTE.length];
        }
    }

    static void zeigeRaum() {
        Raum raum = RAEUME[aktuellerRaum];
        System.out.println("\n--- " + raum.name() + " ---");
        System.out.println(raum.beschreibung());

        String anwesend = "";
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (lebt[i] && aufenthalt[i] == aktuellerRaum) {
                if (!anwesend.isEmpty()) anwesend += ", ";
                anwesend += PERSONEN[i].name();
            }
        }
        if (anwesend.isEmpty()) {
            System.out.println("Niemand ist hier.");
        } else {
            System.out.println("Anwesend: " + anwesend);
        }
    }

    static void raumWechseln(Scanner sc) {
        int[] nachbarn = RAEUME[aktuellerRaum].nachbarn();
        System.out.println("\nWohin?");
        for (int i = 0; i < nachbarn.length; i++) {
            System.out.println((i + 1) + ") " + RAEUME[nachbarn[i]].name());
        }
        System.out.println((nachbarn.length + 1) + ") Zurück");

        int wahl = Main.leseZahl(sc, "Auswahl: ", 1, nachbarn.length + 1);
        if (wahl == nachbarn.length + 1) return;

        int ziel = nachbarn[wahl - 1];
        if (ziel == RAUM_NOTSCHACHT) {
            System.out.println("Die Luke zum Notschacht ist verschlossen.");
            return;   // kostet keine Aktion
        }
        aktuellerRaum = ziel;
        aktionen--;
    }

    /**
     * Fragt nach einer lebenden Person im aktuellen Raum.
     * Gibt den Personen-Index zurück oder -1, wenn niemand gewählt wurde.
     */
    static int waehlePersonImRaum(Scanner sc) {
        int[] auswahl = new int[ANZAHL_PERSONEN];
        int anzahl = 0;
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (lebt[i] && aufenthalt[i] == aktuellerRaum) {
                auswahl[anzahl] = i;
                anzahl++;
            }
        }
        if (anzahl == 0) {
            System.out.println("Hier ist niemand.");
            return -1;
        }
        for (int i = 0; i < anzahl; i++) {
            System.out.println((i + 1) + ") " + PERSONEN[auswahl[i]].name());
        }
        System.out.println((anzahl + 1) + ") Zurück");
        int wahl = Main.leseZahl(sc, "Auswahl: ", 1, anzahl + 1);
        if (wahl == anzahl + 1) return -1;
        return auswahl[wahl - 1];
    }

    static void sprechen(Scanner sc) {
        System.out.println("\nMit wem?");
        int p = waehlePersonImRaum(sc);
        if (p == -1) return;

        int phase = 0;              // Tag 1
        if (tag >= 2) phase = 1;    // Tag 2–3
        if (tag >= 4) phase = 2;    // ab Tag 4
        System.out.println("\n" + PERSONEN[p].name() + ": " + Texte.DIALOGE[p][phase]);
        aktionen--;
    }

    static void untersuchen(Scanner sc) {
        if (tag < 2) {
            System.out.println("Es gibt noch keinen Grund, jemanden zu untersuchen.");
            return;
        }
        System.out.println("\nWen untersuchst du?");
        int p = waehlePersonImRaum(sc);
        if (p == -1) return;

        int puls;
        double temperatur;
        if (p == PERSON_JOHAN) {
            // Der Nachahmer ist "zu perfekt": immer dieselben Lehrbuchwerte
            puls = 72;
            temperatur = 36.8;
        } else {
            // Menschen reagieren auf Stress: Puls steigt mit jedem Tag
            puls = PERSONEN[p].ruhepuls() + tag * 3 + zufall.nextInt(9);
            temperatur = 36.4 + zufall.nextInt(10) / 10.0;
        }
        System.out.println("\nUntersuchung von " + PERSONEN[p].name()
                + " (" + PERSONEN[p].beschreibung() + ")");
        System.out.printf("Puls: %d /min   Temperatur: %.1f °C%n", puls, temperatur);
        aktionen--;
    }

    static void durchsuchen() {
        if (aktuellerRaum == RAUM_GEMEINSCHAFT) {
            System.out.println(Texte.KUCKUCK);
        } else {
            System.out.println("Du durchsuchst den Raum, findest aber nichts Auffälliges.");
        }
        aktionen--;
    }

    // ================= ABEND =================

    static void abend(Scanner sc) {
        System.out.println("\n========== ABEND " + tag + " ==========");
        System.out.println("Alle versammeln sich im Gemeinschaftsraum. Du hast die Waffe.");
        System.out.println("Willst du jemanden töten?");

        int[] auswahl = new int[ANZAHL_PERSONEN];
        int anzahl = 0;
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (lebt[i]) {
                auswahl[anzahl] = i;
                anzahl++;
            }
        }
        System.out.println("0) Niemanden");
        for (int i = 0; i < anzahl; i++) {
            System.out.println((i + 1) + ") " + PERSONEN[auswahl[i]].name());
        }

        int wahl = Main.leseZahl(sc, "Auswahl: ", 0, anzahl);
        if (wahl == 0) {
            System.out.println("Du senkst die Waffe. Niemand sagt ein Wort.");
            return;
        }

        int p = auswahl[wahl - 1];
        lebt[p] = false;
        vomSpielerGetoetet[p] = true;
        System.out.println("\nDu hast " + PERSONEN[p].name() + " getötet.");

        if (p == PERSON_JOHAN) {
            if (anzahlUnschuldigGetoetet() == 0) {
                ende(Texte.ENDE_GUT);
            } else {
                ende(Texte.ENDE_NEUTRAL);
            }
            return;
        }
        pruefeSchlechtesEnde();
    }

    // ================= NACHT =================

    static void nacht() {
        System.out.println("\n========== NACHT " + tag + " ==========");
        System.out.println("Das Licht geht aus. Der Generator brummt.");

        if (naechstesOpfer < OPFER_REIHENFOLGE.length) {
            int opfer = OPFER_REIHENFOLGE[naechstesOpfer];
            naechstesOpfer++;   // die Reihenfolge rückt in jedem Fall weiter

            System.out.println("\n========== MORGEN ==========");
            if (lebt[opfer]) {
                lebt[opfer] = false;
                System.out.println(PERSONEN[opfer].name() + " wird tot im "
                        + RAEUME[aufenthalt[opfer]].name() + " gefunden.");
            } else {
                System.out.println("Diese Nacht ist niemand gestorben.");
            }
        }
        pruefeSchlechtesEnde();
    }

    // ================= ENDEN =================

    /** Schlechtes Ende: höchstens noch ein Mensch neben Johan lebt. */
    static void pruefeSchlechtesEnde() {
        if (spielVorbei) return;
        int menschen = 0;
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (lebt[i] && i != PERSON_JOHAN) menschen++;
        }
        if (menschen <= 1) {
            ende(Texte.ENDE_SCHLECHT);
        }
    }

    static int anzahlUnschuldigGetoetet() {
        int anzahl = 0;
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (vomSpielerGetoetet[i] && i != PERSON_JOHAN) anzahl++;
        }
        return anzahl;
    }

    static void ende(String endtext) {
        System.out.println(endtext);
        System.out.println("\n--- BILANZ ---");
        System.out.println("Überlebte Tage: " + tag);
        System.out.println("Von dir getötet:");
        boolean jemand = false;
        for (int i = 0; i < ANZAHL_PERSONEN; i++) {
            if (vomSpielerGetoetet[i]) {
                String wahrheit = (i == PERSON_JOHAN) ? "der Nachahmer" : "ein Mensch";
                System.out.println("  - " + PERSONEN[i].name() + " (" + wahrheit + ")");
                jemand = true;
            }
        }
        if (!jemand) System.out.println("  niemand");
        spielVorbei = true;
    }

    static void warteAufEnter(Scanner sc) {
        System.out.println("(Weiter mit Enter)");
        sc.nextLine();
        sc.nextLine();
    }
}
