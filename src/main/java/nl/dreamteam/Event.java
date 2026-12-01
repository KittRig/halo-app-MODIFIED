package nl.dreamteam;

import java.time.LocalDateTime;

/** Eén keer afval weggooien: wie, in welke prullenbak, wat en hoeveel punten (tabel: Event). */
public class Event {

    private int eventId;
    private int gebruikerId;
    private int prullenbakId;
    private String soort;          // bijv. "Plastic" of "Papier"
    private double gewicht;        // in kg
    private int punten;
    private LocalDateTime tijdstip;

    public Event(int eventId, int gebruikerId, int prullenbakId, String soort,
                 double gewicht, int punten, LocalDateTime tijdstip) {
        this.eventId = eventId;
        this.gebruikerId = gebruikerId;
        this.prullenbakId = prullenbakId;
        this.soort = soort;
        this.gewicht = gewicht;
        this.punten = punten;
        this.tijdstip = tijdstip;
    }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public int getGebruikerId() { return gebruikerId; }
    public void setGebruikerId(int gebruikerId) { this.gebruikerId = gebruikerId; }

    public int getPrullenbakId() { return prullenbakId; }
    public void setPrullenbakId(int prullenbakId) { this.prullenbakId = prullenbakId; }

    public String getSoort() { return soort; }
    public void setSoort(String soort) { this.soort = soort; }

    public double getGewicht() { return gewicht; }
    public void setGewicht(double gewicht) { this.gewicht = gewicht; }

    public int getPunten() { return punten; }
    public void setPunten(int punten) { this.punten = punten; }

    public LocalDateTime getTijdstip() { return tijdstip; }
    public void setTijdstip(LocalDateTime tijdstip) { this.tijdstip = tijdstip; }
}
