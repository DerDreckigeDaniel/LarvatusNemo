/**
 * Alle festen Spieltexte von Larvatus Nemo.
 * Texte stehen hier getrennt von der Spiellogik, damit Main.java übersichtlich bleibt.
 */
public class Texte {

    public static final String TITEL =
            "\n" +
            "  ===========================================\n" +
            "              L A R V A T U S   N E M O\n" +
            "                der maskierte Niemand\n" +
            "  ===========================================\n";

    public static final String INTRO =
            "\n" +
            "Um 03:12 Uhr heulen die Sirenen. Auf jedem Bildschirm dieselbe Meldung:\n" +
            "WELTWEITER NOTFALL. SUCHEN SIE SOFORT SCHUTZ.\n" +
            "Kein Grund. Keine Erklärung.\n" +
            "\n" +
            "Du bist ehemaliger Militärarzt. Unter deinem Haus liegt dein eigener Bunker.\n" +
            "Als du die Schleuse öffnest, stehen draußen acht Menschen im Regen.\n" +
            "\n" +
            "Du lässt sie herein.\n" +
            "\n" +
            "Einer von ihnen ist kein Mensch.\n";

    public static final String ANLEITUNG =
            "\n" +
            "--- ANLEITUNG ---\n" +
            "\n" +
            "ZIEL\n" +
            "  Unter den acht Menschen in deinem Bunker versteckt sich ein Wesen,\n" +
            "  das Menschen perfekt nachahmt. Finde heraus, wer es ist.\n" +
            "\n" +
            "ABLAUF\n" +
            "  Tag:    Erkunde die Räume, sprich mit den Menschen, untersuche sie.\n" +
            "  Abend:  Du kannst eine Person töten, wenn du dir sicher bist.\n" +
            "  Nacht:  Der Nachahmer schlägt zu. Am Morgen fehlt jemand.\n" +
            "\n" +
            "STEUERUNG\n" +
            "  Du wählst jede Aktion, indem du die Zahl davor eintippst\n" +
            "  und mit Enter bestätigst.\n" +
            "\n" +
            "WICHTIG\n" +
            "  Der Nachahmer lügt nie.\n";

    public static final String HAUPTMENUE =
            "\n" +
            "1) Spiel starten\n" +
            "2) Anleitung\n" +
            "3) Beenden\n";

    public static final String ABSCHIED =
            "\nDie Schleuse bleibt geschlossen. Vorerst.\n";

    // Gesprächszeilen: [Person][Phase]  Phase 0 = Tag 1, 1 = Tag 2–3, 2 = ab Tag 4
    // Johan (Index 0) lügt nie – seine Sätze sind wahr, nur anders gemeint.
    public static final String[][] DIALOGE = {
            { // Johan
                    "„Danke, dass du uns hereingelassen hast. Ich habe so lange nach Menschen wie euch gesucht.“",
                    "„Ich habe schon viele Menschen in ihren letzten Stunden begleitet. Man lernt, ruhig zu bleiben.“",
                    "„Nora hat immer gesagt, wir schaffen das zusammen. Ich glaube ihr.“"
            },
            { // Nora
                    "„Wir kriegen das hin, oder? Ich hab Tee gemacht, für alle. Auch für Pablo.“",
                    "„Ich hab heute Nacht kaum geschlafen. Mir ist so kalt, die ganze Zeit.“",
                    "„Ich hab Angst. Aber wenn ich aufhöre, nett zu sein, hat das Ding schon gewonnen.“"
            },
            { // Vincent
                    "„Lass mich in Ruhe, Doc.“",
                    "„Jeder hier hat einen Tell. Ich bin noch nicht sicher, wessen fehlt.“",
                    "„Am Pokertisch verliert man nicht gegen den, der blufft. Sondern gegen den, der nichts fühlt.“"
            },
            { // Daria
                    "„...“",
                    "„Meine Kinder waren noch im Haus, als die Sirenen kamen. Ich spüre nichts mehr. Ist das normal?“",
                    "„Ihr schaut mich alle an, als wäre ich es. Vielleicht wäre das sogar leichter.“"
            },
            { // Tobias
                    "„Ich war... ich war im Büro, also nicht im Büro, in der Nähe. Ist ja egal.“",
                    "„Ich war gestern Nacht in der Küche! Nein – im Schlafsaal. Ich weiß es nicht mehr!“",
                    "„Okay. Ich hab Rationen gestohlen. Zufrieden? Aber ich hab niemanden umgebracht!“"
            },
            { // Pablo
                    "„Acht Fremde in einem Loch. Toll. Ich behalte euch alle im Auge.“",
                    "„Vincent schleicht nachts rum. Daria redet nicht. Und Johan ist mir zu freundlich.“",
                    "„Ihr werdet sehen, dass ich recht hatte. Wenn's zu spät ist.“"
            },
            { // Marvin
                    "„Wir sollten Regeln aufstellen. Schichten, Rationen, Wachen.“",
                    "„Doc, eine Sache stört mich: Einer von uns hat seit gestern nichts gegessen. Und keinen Hunger.“",
                    "„...“"
            },
            { // Anna
                    "„Johan hat mir draußen geholfen. Ohne ihn wär ich nicht hier.“",
                    "„Johan sagt, wir müssen keine Angst haben, solange wir zusammenbleiben.“",
                    "„Lasst Johan in Ruhe! Er ist der Einzige, der sich um mich kümmert!“"
            }
    };

    public static final String KUCKUCK =
            "\nZwischen den Büchern liegt ein zerlesenes Naturbuch. Eine Seite ist markiert:\n" +
            "\n" +
            "  DER KUCKUCK legt sein Ei in fremde Nester. Es gleicht den Eiern der\n" +
            "  Wirtsvögel bis ins Detail. Das Junge schlüpft zuerst und wirft die\n" +
            "  übrigen Eier aus dem Nest – eines nach dem anderen.\n" +
            "  Die Wirtseltern füttern es weiter. Sie bemerken den Unterschied nie.\n";

    public static final String ENDE_GUT =
            "\nJohan fällt. Für einen Moment sieht er dich an – ohne Schmerz, ohne Angst.\n" +
            "Nur mit Interesse.\n" +
            "Dann ist es vorbei. Du hast den Nachahmer gefunden, ohne einen Unschuldigen zu opfern.\n" +
            "\n*** GUTES ENDE ***";

    public static final String ENDE_NEUTRAL =
            "\nJohan fällt. Es ist vorbei.\n" +
            "Aber die leeren Pritschen im Schlafsaal bleiben leer. Einige davon gehen auf dich.\n" +
            "\n*** NEUTRALES ENDE ***";

    public static final String ENDE_SCHLECHT =
            "\nAm Morgen sitzt Johan am Tisch. Er lächelt nicht mehr.\n" +
            "\n" +
            "„Du hast gut gespielt, Doktor. Du hast gezählt, verglichen, gemessen.\n" +
            "  Ich habe nie gelogen. Du wolltest nur nicht hören, was ich gesagt habe.\n" +
            "  Ihr nennt es Gefühl. Für mich war es nur ein Muster. Ein schönes Muster.“\n" +
            "\n" +
            "Er steht auf. Zum ersten Mal bewegt er sich nicht wie ein Mensch.\n" +
            "\n*** SCHLECHTES ENDE ***";

    // Szene, wenn der Spieler am Abend jemanden tötet (%s = Name)
    public static final String TOETUNG =
            "\n" +
            "   Du hebst die Waffe. Der Raum wird still.\n" +
            "\n" +
            "              . . .\n" +
            "\n" +
            "   ####     ###    #   #    ####    #\n" +
            "   #   #   #   #   ##  #   #        #\n" +
            "   ####    #####   # # #   #  ##    #\n" +
            "   #   #   #   #   #  ##   #   #     \n" +
            "   ####    #   #   #   #    ###     #\n" +
            "\n" +
            "   Die Lampe flackert.   *   *   *\n" +
            "   Ein Stuhl kippt um.\n" +
            "\n" +
            "   %s liegt am Boden.\n" +
            "   Alle sehen dich an.\n" +
            "\n" +
            "   ----------------------------------------\n";
}
