
import java.util.ArrayList;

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

    public Tarif adaGoreAra(String ad) {
        Dugum gecici = bas;

        while (gecici != null) {
            if (gecici.veri.getAd().equalsIgnoreCase(ad.trim())) {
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

        Dugum onceki = bas;
        Dugum simdiki = bas.sonraki;

        while (simdiki != null) {
            if (simdiki.veri.getId() == id) {
                onceki.sonraki = simdiki.sonraki;
                return true;
            }

            onceki = simdiki;
            simdiki = simdiki.sonraki;
        }

        return false;
    }

    public void guncelle(Tarif yeni) {
        Tarif eski = ara(yeni.getId());

        if (eski != null) {
            eski.setAd(yeni.getAd());
            eski.setKategori(yeni.getKategori());
            eski.setSureDk(yeni.getSureDk());
            eski.setKisiSayisi(yeni.getKisiSayisi());
            eski.setMalzemeler(yeni.getMalzemeler());
            eski.setYapilis(yeni.getYapilis());
            eski.setGorselYolu(yeni.getGorselYolu());

            eski.setTarifMalzemeleri(
                new ArrayList<>(yeni.getTarifMalzemeleri())
            );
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
        if (bas == null || bas.sonraki == null) {
            return;
        }

        for (Dugum i = bas; i != null; i = i.sonraki) {
            for (Dugum j = i.sonraki; j != null; j = j.sonraki) {
                if (i.veri.getAd().compareToIgnoreCase(j.veri.getAd()) > 0) {
                    Tarif gecici = i.veri;
                    i.veri = j.veri;
                    j.veri = gecici;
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

    // TARİFLERİ VE TARİF MALZEMELERİNİ DOSYAYA HAZIRLAMA
    public ArrayList<String> satirlariGetir() {

        ArrayList<String> satirlar = new ArrayList<>();

        Dugum gecici = bas;

        while (gecici != null) {

            Tarif tarif = gecici.veri;

            // Tarif bilgileri
            satirlar.add("T;" + tarif.satirYap());

            // Kişi sayısı
            satirlar.add(
                "K;" + tarif.getId() + ";" + tarif.getKisiSayisi()
            );

            // Tarifin ayrı ayrı malzemeleri
            for (TarifMalzemesi malzeme :
                    tarif.getTarifMalzemeleri()) {

                satirlar.add(
                    "I;" + tarif.getId() + ";" +
                    malzeme.getAd() + ";" +
                    malzeme.getMiktar() + ";" +
                    malzeme.getBirim()
                );
            }

            gecici = gecici.sonraki;
        }

        return satirlar;
    }
}


