import java.util.ArrayList;

public class MalzemeListesi {

    private static class Dugum {
        Malzeme veri;
        Dugum sonraki;

        Dugum(Malzeme veri) {
            this.veri = veri;
            this.sonraki = null;
        }
    }

    private Dugum bas;

    public void ekle(Malzeme malzeme) {
        Dugum yeni = new Dugum(malzeme);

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

    public Malzeme ara(int id) {
        Dugum gecici = bas;

        while (gecici != null) {
            if (gecici.veri.getId() == id) {
                return gecici.veri;
            }
            gecici = gecici.sonraki;
        }

        return null;
    }

    // Malzemeyi adına göre bulur.
    public Malzeme adaGoreAra(String ad) {
        Dugum gecici = bas;

        while (gecici != null) {
            if (gecici.veri.getAd().equalsIgnoreCase(ad.trim())) {
                return gecici.veri;
            }
            gecici = gecici.sonraki;
        }

        return null;
    }

    // Kullanılmamış yeni bir ID bulur.
    public int yeniIdBul() {
        int enBuyukId = 0;
        Dugum gecici = bas;

        while (gecici != null) {
            if (gecici.veri.getId() > enBuyukId) {
                enBuyukId = gecici.veri.getId();
            }

            gecici = gecici.sonraki;
        }

        return enBuyukId + 1;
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

    public void guncelle(Malzeme yeni) {
        Malzeme eski = ara(yeni.getId());

        if (eski != null) {
            eski.setAd(yeni.getAd());
            eski.setMiktar(yeni.getMiktar());
            eski.setBirim(yeni.getBirim());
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
                if (i.veri == null || j.veri == null) {
                    continue;
                }

                String adI = i.veri.getAd() == null ? "" : i.veri.getAd();
                String adJ = j.veri.getAd() == null ? "" : j.veri.getAd();

                if (adI.compareToIgnoreCase(adJ) > 0) {
                    Malzeme temp = i.veri;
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

    public ArrayList<String> satirlariGetir() {
        ArrayList<String> veriler = new ArrayList<>();

        Dugum gecici = bas;

        while (gecici != null) {
            veriler.add("M;" + gecici.veri.satirYap());
            gecici = gecici.sonraki;
        }

        return veriler;
    }
}
