
public class TarifMalzemesi {

    private String ad;
    private double miktar;
    private String birim;

    public TarifMalzemesi(String ad, double miktar, String birim) {
        this.ad = ad;
        this.miktar = miktar;
        this.birim = birim;
    }

    public String getAd() {
        return ad;
    }

    public double getMiktar() {
        return miktar;
    }

    public String getBirim() {
        return birim;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public void setMiktar(double miktar) {
        this.miktar = miktar;
    }

    public void setBirim(String birim) {
        this.birim = birim;
    }

    public String satirYap() {
        return ad + ":" + miktar + ":" + birim;
    }
}

