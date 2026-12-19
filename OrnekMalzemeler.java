
import java.io.File;
import java.io.IOException;

public class OrnekMalzemeler {

    public static void ekle(MalzemeListesi liste) {

        // Örnek malzemeler daha önce eklendiyse tekrar ekleme.
        File isaretDosyasi = new File("ornek_malzemeler_eklendi.txt");

        if (isaretDosyasi.exists()) {
            return;
        }

        malzemeEkle(liste, "Domates", 2, "Kg");
        malzemeEkle(liste, "Patates", 3, "Kg");
        malzemeEkle(liste, "Soğan", 2, "Kg");
        malzemeEkle(liste, "Sarımsak", 1, "Adet");
        malzemeEkle(liste, "Yeşil Biber", 1, "Kg");
        malzemeEkle(liste, "Kapya Biber", 1, "Kg");
        malzemeEkle(liste, "Salatalık", 2, "Adet");
        malzemeEkle(liste, "Havuç", 1, "Kg");
        malzemeEkle(liste, "Marul", 2, "Adet");
        malzemeEkle(liste, "Maydanoz", 1, "Demet");
        malzemeEkle(liste, "Dereotu", 1, "Demet");
        malzemeEkle(liste, "Roka", 1, "Demet");
        malzemeEkle(liste, "Limon", 5, "Adet");
        malzemeEkle(liste, "Mantar", 1, "Kg");
        malzemeEkle(liste, "Brokoli", 1, "Adet");
        malzemeEkle(liste, "Ispanak", 1, "Kg");
        malzemeEkle(liste, "Kabak", 1, "Kg");
        malzemeEkle(liste, "Patlıcan", 2, "Adet");
        malzemeEkle(liste, "Bezelye", 1, "Kg");
        malzemeEkle(liste, "Taze Fasulye", 1, "Kg");

        malzemeEkle(liste, "Kuru Fasulye", 1, "Kg");
        malzemeEkle(liste, "Nohut", 1, "Kg");
        malzemeEkle(liste, "Kırmızı Mercimek", 1, "Kg");
        malzemeEkle(liste, "Yeşil Mercimek", 1, "Kg");
        malzemeEkle(liste, "Pirinç", 2, "Kg");
        malzemeEkle(liste, "Bulgur", 1, "Kg");
        malzemeEkle(liste, "Makarna", 3, "Paket");
        malzemeEkle(liste, "Şehriye", 1, "Paket");
        malzemeEkle(liste, "Un", 2, "Kg");
        malzemeEkle(liste, "İrmik", 1, "Kg");

        malzemeEkle(liste, "Tavuk", 2, "Kg");
        malzemeEkle(liste, "Kıyma", 1, "Kg");
        malzemeEkle(liste, "Kuşbaşı Et", 1, "Kg");
        malzemeEkle(liste, "Yumurta", 10, "Adet");
        malzemeEkle(liste, "Süt", 2, "Litre");
        malzemeEkle(liste, "Yoğurt", 1, "Kg");
        malzemeEkle(liste, "Beyaz Peynir", 500, "Gr");
        malzemeEkle(liste, "Kaşar Peyniri", 500, "Gr");
        malzemeEkle(liste, "Tereyağı", 250, "Gr");

        malzemeEkle(liste, "Zeytinyağı", 1, "Litre");
        malzemeEkle(liste, "Sıvı Yağ", 1, "Litre");
        malzemeEkle(liste, "Salça", 1, "Kg");
        malzemeEkle(liste, "Şeker", 1, "Kg");
        malzemeEkle(liste, "Bal", 1, "Kavanoz");
        malzemeEkle(liste, "Tuz", 1, "Paket");
        malzemeEkle(liste, "Karabiber", 1, "Paket");
        malzemeEkle(liste, "Pul Biber", 1, "Paket");
        malzemeEkle(liste, "Nane", 1, "Paket");
        malzemeEkle(liste, "Kekik", 1, "Paket");
        malzemeEkle(liste, "Tarçın", 1, "Paket");

        try {
            isaretDosyasi.createNewFile();
        } catch (IOException e) {
            System.out.println(
                "Örnek malzeme işaret dosyası oluşturulamadı: "
                + e.getMessage()
            );
        }
    }

    private static void malzemeEkle(
            MalzemeListesi liste,
            String ad,
            double miktar,
            String birim) {

        // Var olan malzemeyi tekrar ekleme.
        if (liste.adaGoreAra(ad) == null) {

            int yeniId = liste.yeniIdBul();

            liste.ekle(
                new Malzeme(yeniId, ad, miktar, birim)
            );
        }
    }
}
