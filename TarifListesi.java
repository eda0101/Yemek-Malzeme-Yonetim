
public class TarifListesi {

    private static class Dugum {
        Tarif veri;
        Dugum sonraki;

        Dugum(Tarif veri) {
            this.veri = veri;
            this.sonraki = null;
        }
    }

    private Dugum bas;

    public void ekle(Tarif tarif) {
        Dugum yeni = new Dugum(tarif);

        if (bas == null) {
            bas = yeni;
            return;
        }

        Dugum gecici = bas;

        while (gecici.sonraki != null) {
            gecici = gecici.sonraki;
        }

        gecici.sonraki = yeni;
    }

    public Tarif ara(int id) {
        Dugum gecici = bas;

        while (gecici != null) {
            if (gecici.veri.getId() == id) {
                return gecici.veri;
            }
            gecici = gecici.sonraki;
        }

        return null;
    }

    public boolean sil(int id) {
        if (bas == null) {
            return false;
        }

        if (bas.veri.getId() == id) {
            bas = bas.sonraki;
            return true;
        }

        Dugum gecici = bas;

        while (gecici.sonraki != null) {
            if (gecici.sonraki.veri.getId() == id) {
                gecici.sonraki = gecici.sonraki.sonraki;
                return true;
            }
            gecici = gecici.sonraki;
        }

        return false;
    }

    public void guncelle(Tarif yeni) {
        Tarif eski = ara(yeni.getId());

        if (eski != null) {
            eski.setAd(yeni.getAd());
            eski.setKategori(yeni.getKategori());
            eski.setSureDk(yeni.getSureDk());
            eski.setMalzemeler(yeni.getMalzemeler());
        }
    }

    public int boyut() {
        int sayac = 0;
        Dugum gecici = bas;

        while (gecici != null) {
            sayac++;
            gecici = gecici.sonraki;
        }

        return sayac;
    }

    public void sirala() {
        for (Dugum i = bas; i != null; i = i.sonraki) {
            for (Dugum j = i.sonraki; j != null; j = j.sonraki) {
                if (i.veri.getAd().compareToIgnoreCase(
                        j.veri.getAd()) > 0) {

                    Tarif temp = i.veri;
                    i.veri = j.veri;
                    j.veri = temp;
                }
            }
        }
    }

    public void yazdir() {
        Dugum gecici = bas;

        while (gecici != null) {
            System.out.println(gecici.veri.satirYap());
            gecici = gecici.sonraki;
        }
    }

    public java.util.ArrayList<String> satirlariGetir() {
        java.util.ArrayList<String> veriler =
                new java.util.ArrayList<>();

        Dugum gecici = bas;

        while (gecici != null) {
            veriler.add("T;" + gecici.veri.satirYap());
            gecici = gecici.sonraki;
        }

        return veriler;
    }
}


