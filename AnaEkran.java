
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;

public class AnaEkran extends Application {

    private TarifListesi tarifListesi = new TarifListesi();
    private MalzemeListesi malzemeListesi = new MalzemeListesi();

    private DosyaYonetimi dosya =
            new DosyaYonetimi("veriler.yemek");

    @Override
    public void start(Stage stage) {

        // Önce kayıtlı verileri yükle
        verileriYukle();

        // Örnek tarifleri ekle
        OrnekTarifler.ekle(tarifListesi);

        // Daha önce eklenmiş tariflerin boş malzemelerini güncelle
        OrnekTarifler.malzemeleriGuncelle(tarifListesi);

        // Örnek malzemeleri ekle
        OrnekMalzemeler.ekle(malzemeListesi);

        // Güncel tarifleri ve malzemeleri kaydet
        verileriKaydet();

        Label logo = new Label("❧");
        logo.setFont(Font.font("Georgia", 42));
        logo.setStyle("-fx-text-fill: #71835B;");

        Label baslik = new Label("Yemek ve Tarif Yönetimi");
        baslik.setFont(Font.font("Georgia", 30));
        baslik.setStyle("-fx-text-fill: #40563A;");

        Label altBaslik = new Label(
                "Gelenekten gelen lezzetler, özenle yönetilen tarifler."
        );
        altBaslik.setFont(Font.font("Arial", 14));
        altBaslik.setStyle("-fx-text-fill: #827765;");

        VBox baslikBolumu = new VBox(8, logo, baslik, altBaslik);
        baslikBolumu.setAlignment(Pos.CENTER);
        baslikBolumu.setPadding(new Insets(35, 20, 25, 20));

        Label tarifIkon = new Label("♨");
        tarifIkon.setFont(Font.font("Georgia", 38));
        tarifIkon.setStyle("-fx-text-fill: #A66B43;");

        Label tarifBaslik = new Label("Tarif İşlemleri");
        tarifBaslik.setFont(Font.font("Georgia", 22));
        tarifBaslik.setStyle("-fx-text-fill: #40563A;");

        Label tarifAciklama = new Label(
                "Tarif ekleyin, düzenleyin,\nsilin ve tariflerinizi sorgulayın."
        );
        tarifAciklama.setFont(Font.font("Arial", 13));
        tarifAciklama.setStyle("-fx-text-fill: #827765;");
        tarifAciklama.setAlignment(Pos.CENTER);

        Button tarifButonu = new Button("Tarifleri Yönet");
        butonStili(tarifButonu, "#647A50");

        tarifButonu.setOnAction(e -> {
            new TarifEkrani(
                    tarifListesi,
                    malzemeListesi,
                    dosya
            ).goster();
        });

        VBox tarifKarti = new VBox(
                15,
                tarifIkon,
                tarifBaslik,
                tarifAciklama,
                tarifButonu
        );

        kartStili(tarifKarti);
        tarifKarti.setAlignment(Pos.CENTER);
        tarifKarti.setPrefWidth(300);

        Label malzemeIkon = new Label("❋");
        malzemeIkon.setFont(Font.font("Georgia", 38));
        malzemeIkon.setStyle("-fx-text-fill: #A66B43;");

        Label malzemeBaslik = new Label("Malzeme İşlemleri");
        malzemeBaslik.setFont(Font.font("Georgia", 22));
        malzemeBaslik.setStyle("-fx-text-fill: #40563A;");

        Label malzemeAciklama = new Label(
                "Malzeme ekleyin, düzenleyin,\nsilin ve kayıtlarınızı sorgulayın."
        );
        malzemeAciklama.setFont(Font.font("Arial", 13));
        malzemeAciklama.setStyle("-fx-text-fill: #827765;");
        malzemeAciklama.setAlignment(Pos.CENTER);

        Button malzemeButonu = new Button("Malzemeleri Yönet");
        butonStili(malzemeButonu, "#647A50");

        malzemeButonu.setOnAction(e -> {
            new MalzemeEkrani(
                    tarifListesi,
                    malzemeListesi,
                    dosya
            ).goster();
        });

        VBox malzemeKarti = new VBox(
                15,
                malzemeIkon,
                malzemeBaslik,
                malzemeAciklama,
                malzemeButonu
        );

        kartStili(malzemeKarti);
        malzemeKarti.setAlignment(Pos.CENTER);
        malzemeKarti.setPrefWidth(300);

        HBox kartlar = new HBox(25, tarifKarti, malzemeKarti);
        kartlar.setAlignment(Pos.CENTER);

        Label tarifSayisi = new Label(
                "Toplam Tarif\n" + tarifListesi.boyut()
        );

        Label malzemeSayisi = new Label(
                "Toplam Malzeme\n" + malzemeListesi.boyut()
        );

        istatistikStili(tarifSayisi);
        istatistikStili(malzemeSayisi);

        HBox istatistikler = new HBox(
                20,
                tarifSayisi,
                malzemeSayisi
        );

        istatistikler.setAlignment(Pos.CENTER);

        Label altMesaj = new Label(
                "Güzel tarifler, güzel sofralar...  ♡  Afiyet olsun!"
        );

        altMesaj.setFont(Font.font("Georgia", 16));
        altMesaj.setStyle("-fx-text-fill: #A66B43;");
        altMesaj.setPadding(new Insets(15));

        Button cikisButonu = new Button("Çıkış");
        cikisButonu.setStyle(
                "-fx-background-color: #B9785C;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 9 30;" +
                "-fx-cursor: hand;"
        );

        cikisButonu.setOnAction(e -> stage.close());

        VBox altBolum = new VBox(10, altMesaj, cikisButonu);
        altBolum.setAlignment(Pos.CENTER);
        altBolum.setPadding(new Insets(15));

        VBox anaDuzen = new VBox(
                20,
                baslikBolumu,
                kartlar,
                istatistikler,
                altBolum
        );

        anaDuzen.setAlignment(Pos.CENTER);
        anaDuzen.setPadding(new Insets(20));
        anaDuzen.setStyle("-fx-background-color: #F7F3E9;");

        Scene scene = new Scene(anaDuzen, 850, 700);

        stage.setTitle("Yemek ve Tarif Yönetim Sistemi");
        stage.setMinWidth(750);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();
    }

    // BÜTÜN VERİLERİ KAYDET
    private void verileriKaydet() {

        ArrayList<String> kayitlar = new ArrayList<>();

        kayitlar.addAll(tarifListesi.satirlariGetir());
        kayitlar.addAll(malzemeListesi.satirlariGetir());

        dosya.dosyayaYaz(kayitlar);
    }

    private void kartStili(VBox kart) {
        kart.setPadding(new Insets(30));
        kart.setStyle(
                "-fx-background-color: #FFFDF7;" +
                "-fx-background-radius: 22;" +
                "-fx-border-color: #E5DDCB;" +
                "-fx-border-radius: 22;" +
                "-fx-border-width: 1;" +
                "-fx-effect: dropshadow(gaussian, #D9D0BE, 12, 0.15, 0, 4);"
        );
    }

    private void butonStili(Button buton, String renk) {
        buton.setPrefWidth(210);
        buton.setPrefHeight(43);
        buton.setStyle(
                "-fx-background-color: " + renk + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;" +
                "-fx-cursor: hand;"
        );
    }

    private void istatistikStili(Label etiket) {
        etiket.setFont(Font.font("Georgia", 17));
        etiket.setAlignment(Pos.CENTER);
        etiket.setPrefWidth(230);
        etiket.setPadding(new Insets(20));
        etiket.setStyle(
                "-fx-background-color: #E8EBD9;" +
                "-fx-text-fill: #40563A;" +
                "-fx-background-radius: 18;"
        );
    }

    // DOSYADAKİ VERİLERİ YÜKLE
    private void verileriYukle() {

        for (String satir : dosya.dosyadanOku()) {

            String[] bilgiler = satir.split(";", -1);

            try {

                // TARİF BİLGİLERİ
                if (bilgiler.length >= 6
                        && bilgiler[0].equals("T")) {

                    int id = Integer.parseInt(bilgiler[1]);
                    String ad = bilgiler[2];
                    String kategori = bilgiler[3];
                    int sure = Integer.parseInt(bilgiler[4]);
                    String malzemeler = bilgiler[5];

                    String yapilis = "";
                    String gorselYolu = "";

                    if (bilgiler.length >= 8) {
                        yapilis = bilgiler[6];
                        gorselYolu = bilgiler[7];
                    }

                    Tarif tarif = new Tarif(
                            id,
                            ad,
                            kategori,
                            sure,
                            malzemeler,
                            yapilis,
                            gorselYolu
                    );

                    tarifListesi.ekle(tarif);
                }

                // KİŞİ SAYISI
                else if (bilgiler.length == 3
                        && bilgiler[0].equals("K")) {

                    int id = Integer.parseInt(bilgiler[1]);
                    int kisiSayisi = Integer.parseInt(bilgiler[2]);

                    Tarif tarif = tarifListesi.ara(id);

                    if (tarif != null) {
                        tarif.setKisiSayisi(kisiSayisi);
                    }
                }

                // TARİF MALZEMELERİ
                else if (bilgiler.length == 5
                        && bilgiler[0].equals("I")) {

                    int id = Integer.parseInt(bilgiler[1]);
                    String ad = bilgiler[2];
                    double miktar = Double.parseDouble(bilgiler[3]);
                    String birim = bilgiler[4];

                    Tarif tarif = tarifListesi.ara(id);

                    if (tarif != null) {
                        tarif.getTarifMalzemeleri().add(
                                new TarifMalzemesi(ad, miktar, birim)
                        );
                    }
                }

                // STOK MALZEMELERİ
                else if (bilgiler.length == 5
                        && bilgiler[0].equals("M")) {

                    Malzeme malzeme = new Malzeme(
                            Integer.parseInt(bilgiler[1]),
                            bilgiler[2],
                            Double.parseDouble(bilgiler[3]),
                            bilgiler[4]
                    );

                    malzemeListesi.ekle(malzeme);
                }

            } catch (NumberFormatException hata) {
                System.out.println("Hatalı kayıt: " + satir);
            }
        }

        tarifListesi.sirala();
        malzemeListesi.sirala();

        System.out.println("Bütün veriler yüklendi.");
        System.out.println("Tarif sayısı: " + tarifListesi.boyut());
        System.out.println("Malzeme sayısı: " + malzemeListesi.boyut());
    }

    public static void main(String[] args) {
        launch(args);
    }
}

