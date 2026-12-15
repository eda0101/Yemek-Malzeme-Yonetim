
public class Tarif {
    private int id;
    private String ad;
    private String kategori;
    private int sureDk;
    private String malzemeler;

    public Tarif(int id, String ad, String kategori,
                 int sureDk, String malzemeler) {
        this.id = id;
        this.ad = ad;
        this.kategori = kategori;
        this.sureDk = sureDk;
        this.malzemeler = malzemeler;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getKategori() { return kategori; }
    public int getSureDk() { return sureDk; }
    public String getMalzemeler() { return malzemeler; }

    public void setAd(String ad) { this.ad = ad; }
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    public void setSureDk(int sureDk) {
        this.sureDk = sureDk;
    }
    public void setMalzemeler(String malzemeler) {
        this.malzemeler = malzemeler;
    }

    public String satirYap() {
        return id + ";" + ad + ";" + kategori + ";"
                + sureDk + ";" + malzemeler;
    }
}
