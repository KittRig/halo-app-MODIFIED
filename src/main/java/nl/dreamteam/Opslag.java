package nl.dreamteam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * TIJDELIJKE opslag in het geheugen, met wat testgegevens.
 * Zodra er een database is, vervang je de lijsten hieronder door database-aanroepen.
 * Alles is static, net als bij Sessie. De gegevens zijn weg zodra de app sluit.
 */
public class Opslag {

    private static final List<Gebruiker> gebruikers = new ArrayList<>();
    private static final List<Beheerder> beheerders = new ArrayList<>();
    private static final List<Prullenbak> prullenbakken = new ArrayList<>();
    private static final List<Event> events = new ArrayList<>();

    static {
        gebruikers.add(new Gebruiker(1, "Jane Doe", "jane", "gebruiker@halo.nl", "test", 48210, 5));
        gebruikers.add(new Gebruiker(2, "Tim de Vries", "tim", "tim@halo.nl", "test", 31500, 4));
        gebruikers.add(new Gebruiker(3, "Sanne Bakker", "sanne", "sanne@halo.nl", "test", 12840, 2));

        beheerders.add(new Beheerder(1, "Piet Jansen", "admin@halo.nl", "test"));

        prullenbakken.add(new Prullenbak(1, "HALO-001", "Hoofdgebouw"));
        prullenbakken.add(new Prullenbak(2, "HALO-002", "Kantine"));
        prullenbakken.add(new Prullenbak(3, "HALO-003", "Schoolplein"));

        LocalDateTime nu = LocalDateTime.now().withSecond(0).withNano(0);
        events.add(new Event(1, 1, 1, "Plastic", 0.4, 40, nu.minusHours(1)));
        events.add(new Event(2, 2, 2, "Papier", 1.2, 60, nu.minusHours(3)));
        events.add(new Event(3, 1, 3, "Glas", 0.8, 80, nu.minusDays(1)));
        events.add(new Event(4, 3, 1, "Restafval", 0.5, 10, nu.minusDays(1).minusHours(2)));
        events.add(new Event(5, 2, 2, "Plastic", 0.3, 30, nu.minusDays(2)));
        events.add(new Event(6, 1, 1, "Papier", 0.9, 45, nu.minusDays(3)));
    }

    private Opslag() { }   // niet bedoeld om aan te maken

    // Alle gegevens (kopieën, zodat je de lijsten niet per ongeluk van buitenaf aanpast)
    public static List<Gebruiker> getGebruikers() { return new ArrayList<>(gebruikers); }
    public static List<Beheerder> getBeheerders() { return new ArrayList<>(beheerders); }
    public static List<Prullenbak> getPrullenbakken() { return new ArrayList<>(prullenbakken); }
    public static List<Event> getEvents() { return new ArrayList<>(events); }

    // Zoeken
    public static Gebruiker zoekGebruiker(int id) {
        for (Gebruiker g : gebruikers) if (g.getGebruikerId() == id) return g;
        return null;
    }

    public static Prullenbak zoekPrullenbak(int id) {
        for (Prullenbak p : prullenbakken) if (p.getPrullenbakId() == id) return p;
        return null;
    }

    public static boolean emailBestaat(String email) {
        for (Gebruiker g : gebruikers) if (g.getEmail().equalsIgnoreCase(email)) return true;
        for (Beheerder b : beheerders) if (b.getEmail().equalsIgnoreCase(email)) return true;
        return false;
    }

    // Inloggen: geeft het account terug, of null als e-mail/wachtwoord niet klopt
    public static Gebruiker zoekGebruiker(String email, String wachtwoord) {
        for (Gebruiker g : gebruikers) {
            if (g.getEmail().equalsIgnoreCase(email) && g.getWachtwoord().equals(wachtwoord)) return g;
        }
        return null;
    }

    public static Beheerder zoekBeheerder(String email, String wachtwoord) {
        for (Beheerder b : beheerders) {
            if (b.getEmail().equalsIgnoreCase(email) && b.getWachtwoord().equals(wachtwoord)) return b;
        }
        return null;
    }

    // Toevoegen: geeft het nieuwe account een eigen id
    public static Gebruiker nieuweGebruiker(String email, String wachtwoord) {
        int id = gebruikers.size() + 1;
        Gebruiker g = new Gebruiker(id, "", email, email, wachtwoord, 0, 1);
        gebruikers.add(g);
        return g;
    }
}
