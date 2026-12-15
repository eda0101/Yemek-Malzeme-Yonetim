
public class Main {

    public static void main(String[] args) {

        TarifListesi tarifListesi = new TarifListesi();
        MalzemeListesi malzemeListesi = new MalzemeListesi();

        DosyaYonetimi dosya =
                new DosyaYonetimi("veriler.yemek");

        // Dosyadan verileri oku
        for (String satir : dosya.dosyadanOku()) {

            String[] bilgiler = satir.split(";", 6);

            try {
                if (bilgiler.length == 6 &&
                        bilgiler[0].equals("T")) {

                    Tarif tarif = new Tarif(
                            Integer.parseInt(bilgiler[1]),
                            bilgiler[2],
                            bilgiler[3],
                            Integer.parseInt(bilgiler[4]),
                            bilgiler[5]
                    );

                    tarifListesi.ekle(tarif);
                }

                else if (bilgiler.length == 5 &&
                        bilgiler[0].equals("M")) {

                    Malzeme malzeme = new Malzeme(
                            Integer.parseInt(bilgiler[1]),
                            bilgiler[2],
                            Double.parseDouble(bilgiler[3]),
                            bilgiler[4]
                    );

                    malzemeListesi.ekle(malzeme);
                }

            } catch (NumberFormatException e) {
                System.out.println("Hatalı kayıt: " + satir);
            }
        }

        // Tarifleri sırala
        tarifListesi.sirala();

        // Malzemeleri sırala
        malzemeListesi.sirala();

        // Listeleri ekrana yazdır
        System.out.println("TARİFLER:");
        tarifListesi.yazdir();
        System.out.println("Toplam tarif: " + tarifListesi.boyut());

        System.out.println("\nMALZEMELER:");
        malzemeListesi.yazdir();
        System.out.println("Toplam malzeme: " + malzemeListesi.boyut());

        // Bütün verileri tek listede birleştir
        java.util.ArrayList<String> tumVeriler =
                new java.util.ArrayList<>();

        tumVeriler.addAll(tarifListesi.satirlariGetir());
        tumVeriler.addAll(malzemeListesi.satirlariGetir());

        // Dosyaya kaydet
        dosya.dosyayaYaz(tumVeriler);
    }
}

