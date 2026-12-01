package nl.dreamteam;

/** Een gewone gebruiker van de app (tabel: Gebruiker). */
public class Gebruiker {

    private int gebruikerId;
    private String naam;
    private String gebruikersnaam;
    private String email;
    private String wachtwoord;
    private int punten;
    private int level;

    public Gebruiker(int gebruikerId, String naam, String gebruikersnaam, String email,
                     String wachtwoord, int punten, int level) {
        this.gebruikerId = gebruikerId;
        this.naam = naam;
        this.gebruikersnaam = gebruikersnaam;
        this.email = email;
        this.wachtwoord = wachtwoord;
        this.punten = punten;
        this.level = level;
    }

    public int getGebruikerId() { return gebruikerId; }
    public void setGebruikerId(int gebruikerId) { this.gebruikerId = gebruikerId; }

    public String getNaam() { return naam; }
    public void setNaam(String naam) { this.naam = naam; }

    public String getGebruikersnaam() { return gebruikersnaam; }
    public void setGebruikersnaam(String gebruikersnaam) { this.gebruikersnaam = gebruikersnaam; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWachtwoord() { return wachtwoord; }
    public void setWachtwoord(String wachtwoord) { this.wachtwoord = wachtwoord; }

    public int getPunten() { return punten; }
    public void setPunten(int punten) { this.punten = punten; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
}
