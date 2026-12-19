import java.util.List;
import javafx.application.Platform;

public class Main {

    public static void main(String[] args) {

        TarifListesi tarifListesi = new TarifListesi();
        MalzemeListesi malzemeListesi = new MalzemeListesi();

        DosyaYonetimi dosya = new DosyaYonetimi("veriler.yemek");

        List<String> satirlar = dosya.dosyadanOku();
        if (satirlar != null) {
            for (String satir : satirlar) {

                String[] bilgiler = satir.split(";", -1);

                try {
                    if (bilgiler.length >= 6 && bilgiler[0].equals("T")) {

                        Tarif tarif = new Tarif(
                                Integer.parseInt(bilgiler[1]),
                                bilgiler[2],
                                bilgiler[3],
                                Integer.parseInt(bilgiler[4]),
                                bilgiler[5]
                        );

                        tarifListesi.ekle(tarif);

                    } else if (bilgiler.length == 5 && bilgiler[0].equals("M")) {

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
        }

        tarifListesi.sirala();
        malzemeListesi.sirala();

        System.out.println("Veriler yüklendi.");

        Platform.startup(() -> {
            TarifEkrani ekran = new TarifEkrani(
                    tarifListesi,
                    malzemeListesi,
                    dosya
            );
            ekran.goster();
        });
    }
}

