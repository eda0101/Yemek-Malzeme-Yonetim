
import java.util.ArrayList;

public class Tarif {

    private int id;
    private String ad;
    private String kategori;
    private int sureDk;
    private int kisiSayisi;
    private String malzemeler;
    private String yapilis;
    private String gorselYolu;

    private ArrayList<TarifMalzemesi> tarifMalzemeleri;

    public Tarif(int id, String ad, String kategori,
                 int sureDk, String malzemeler) {
        this(id, ad, kategori, sureDk, malzemeler, "", "");
    }

    public Tarif(int id, String ad, String kategori,
                 int sureDk, String malzemeler,
                 String yapilis, String gorselYolu) {

        this.id = id;
        this.ad = ad;
        this.kategori = kategori;
        this.sureDk = sureDk;
        this.kisiSayisi = 2;
        this.malzemeler = malzemeler;
        this.yapilis = yapilis;
        this.gorselYolu = gorselYolu;
        this.tarifMalzemeleri = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getKategori() { return kategori; }
    public int getSureDk() { return sureDk; }
    public int getKisiSayisi() { return kisiSayisi; }
    public String getMalzemeler() { return malzemeler; }
    public String getYapilis() { return yapilis; }
    public String getGorselYolu() { return gorselYolu; }

    public ArrayList<TarifMalzemesi> getTarifMalzemeleri() {
        return tarifMalzemeleri;
    }

    public void setAd(String ad) { this.ad = ad; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setSureDk(int sureDk) { this.sureDk = sureDk; }
    public void setKisiSayisi(int kisiSayisi) {
        this.kisiSayisi = kisiSayisi;
    }
    public void setMalzemeler(String malzemeler) {
        this.malzemeler = malzemeler;
    }
    public void setYapilis(String yapilis) {
        this.yapilis = yapilis;
    }
    public void setGorselYolu(String gorselYolu) {
        this.gorselYolu = gorselYolu;
    }

    public void setTarifMalzemeleri(
            ArrayList<TarifMalzemesi> tarifMalzemeleri) {
        this.tarifMalzemeleri = tarifMalzemeleri;
    }

    public String satirYap() {
        return id + ";" + ad + ";" + kategori + ";"
                + sureDk + ";" + malzemeler + ";"
                + yapilis + ";" + gorselYolu;
    }
}
