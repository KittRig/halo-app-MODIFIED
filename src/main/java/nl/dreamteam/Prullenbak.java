package nl.dreamteam;

/** Een slimme prullenbak waar een gebruiker mee kan verbinden via een code (tabel: Prullenbak). */
public class Prullenbak {

    private int prullenbakId;
    private String code;
    private String locatie;

    public Prullenbak(int prullenbakId, String code, String locatie) {
        this.prullenbakId = prullenbakId;
        this.code = code;
        this.locatie = locatie;
    }

    public int getPrullenbakId() { return prullenbakId; }
    public void setPrullenbakId(int prullenbakId) { this.prullenbakId = prullenbakId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getLocatie() { return locatie; }
    public void setLocatie(String locatie) { this.locatie = locatie; }
}
