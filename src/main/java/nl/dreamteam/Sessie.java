package nl.dreamteam;

/**
 * Houdt bij wie er ingelogd is, zodat elk scherm dat kan opvragen.
 * Alles is static, dus er hoeft nergens een Sessie-object gemaakt te worden:
 *
 *   Gebruiker g = Sessie.getGebruiker();   // null als er niemand (of een beheerder) is ingelogd
 */
public class Sessie {

    private static Gebruiker gebruiker;
    private static Beheerder beheerder;

    private Sessie() { }   // niet bedoeld om aan te maken

    public static void inloggen(Gebruiker g) {
        gebruiker = g;
        beheerder = null;
    }

    public static void inloggen(Beheerder b) {
        beheerder = b;
        gebruiker = null;
    }

    public static void uitloggen() {
        gebruiker = null;
        beheerder = null;
    }

    public static Gebruiker getGebruiker() { return gebruiker; }
    public static Beheerder getBeheerder() { return beheerder; }

    public static boolean isIngelogd() { return gebruiker != null || beheerder != null; }
    public static boolean isBeheerder() { return beheerder != null; }
}
