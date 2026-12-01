package nl.dreamteam;

/** Een beheerder (admin) van de app (tabel: Beheerder). */
public class Beheerder {

    private int beheerderId;
    private String naam;
    private String email;
    private String wachtwoord;

    public Beheerder(int beheerderId, String naam, String email, String wachtwoord) {
        this.beheerderId = beheerderId;
        this.naam = naam;
        this.email = email;
        this.wachtwoord = wachtwoord;
    }

    public int getBeheerderId() { return beheerderId; }
    public void setBeheerderId(int beheerderId) { this.beheerderId = beheerderId; }

    public String getNaam() { return naam; }
    public void setNaam(String naam) { this.naam = naam; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWachtwoord() { return wachtwoord; }
    public void setWachtwoord(String wachtwoord) { this.wachtwoord = wachtwoord; }
}
