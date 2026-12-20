
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.stream.Collectors;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class TarifEkrani {

    private TarifListesi tarifListesi;
    private MalzemeListesi malzemeListesi;
    private DosyaYonetimi dosya;

    // Stack
    private Yigin<String> sonGoruntulenenler = new Yigin<>();
    private Label sonGoruntulenenEtiketi =
            new Label("Henüz görüntülenen tarif yok.");

    // Queue
    private Kuyruk<String> tarifGoruntulemeKuyrugu = new Kuyruk<>();
    private Label kuyrukDurumEtiketi =
            new Label("Görüntüleme kuyruğu boş.");

    // Favoriler
    private HashSet<Integer> favoriler = new HashSet<>();
    private boolean sadeceFavoriler = false;

    private Button favorileriGosterButonu;

    // Rastgele tarif
    private Random rastgele = new Random();

    private TextField idAlani = new TextField();
    private TextField adAlani = new TextField();
    private TextField kategoriAlani = new TextField();
    private TextField sureAlani = new TextField();

    private ComboBox<String> kategoriFiltre = new ComboBox<>();

    // YENİ: Sıralama seçimi
    private ComboBox<String> siralamaSecimi = new ComboBox<>();

    private TextField malzemeAdiAlani = new TextField();
    private TextField miktarAlani = new TextField();

    private ComboBox<String> birimSecimi = new ComboBox<>();

    private TextField kisiSayisiAlani = new TextField();
    private TextField hedefKisiAlani = new TextField();

    private TextField gorselYoluAlani = new TextField();
    private TextArea yapilisAlani = new TextArea();
    private TextField aramaAlani = new TextField();

    private ImageView resimGosterge = new ImageView();

    private Label resimDurumEtiketi =
            new Label("Görsel seçilmedi");

    private TextArea seciliTarifDetayAlani = new TextArea();

    private ListView<String> tarifMalzemeListesi = new ListView<>();

    private ObservableList<String> gorunenMalzemeler =
            FXCollections.observableArrayList();

    private ArrayList<TarifMalzemesi> tarifMalzemeleri =
            new ArrayList<>();

    private VBox katalogAlani = new VBox(18);

    private final String arkaPlan = "#F7F3E9";
    private final String yesil = "#647A50";
    private final String koyuYesil = "#40563A";

    public TarifEkrani(
            TarifListesi tarifListesi,
            MalzemeListesi malzemeListesi,
            DosyaYonetimi dosya) {

        this.tarifListesi = tarifListesi;
        this.malzemeListesi = malzemeListesi;
        this.dosya = dosya;

        favorileriYukle();
    }

    // =====================================================
    // ANA EKRAN
    // =====================================================

    public void goster() {

        Stage pencere = new Stage();
        pencere.setTitle("Tarif İşlemleri");

        Button geriButonu = new Button("← Ana Menüye Dön");
        butonStili(geriButonu, "#A88F78");
        geriButonu.setOnAction(e -> pencere.close());

        Button rastgeleTarifButonu =
                new Button("🎲 Rastgele Tarif Öner");

        butonStili(rastgeleTarifButonu, "#C28D7B");
        rastgeleTarifButonu.setPrefHeight(40);
        rastgeleTarifButonu.setOnAction(e -> rastgeleTarifOner());

        HBox ustSatir = new HBox(
                15,
                geriButonu,
                rastgeleTarifButonu
        );

        ustSatir.setAlignment(Pos.CENTER_LEFT);

        idAlani.setPromptText("Tarif ID");
        adAlani.setPromptText("Tarif adı");
        kategoriAlani.setPromptText("Kategori");
        sureAlani.setPromptText("Hazırlama süresi (dakika)");

        malzemeAdiAlani.setPromptText("Malzeme adı");
        miktarAlani.setPromptText("Miktar");

        kisiSayisiAlani.setPromptText("Tarif kaç kişilik?");
        kisiSayisiAlani.setText("2");

        hedefKisiAlani.setPromptText(
                "Kaç kişilik hazırlayacaksınız?"
        );
        hedefKisiAlani.setText("2");

        birimSecimi.setItems(
                FXCollections.observableArrayList(
                        "Adet", "Kg", "Gram", "Litre", "Mililitre",
                        "Su Bardağı", "Yemek Kaşığı",
                        "Tatlı Kaşığı", "Çay Kaşığı",
                        "Paket", "Dilim"
                )
        );

        birimSecimi.setValue("Adet");
        birimSecimi.setMaxWidth(Double.MAX_VALUE);

        gorselYoluAlani.setPromptText("Görsel yolu");

        yapilisAlani.setPromptText(
                "Tarifin yapılış adımlarını yazın..."
        );

        aramaAlani.setPromptText(
                "ID veya tarif adına göre ara"
        );

        String alanStili =
                "-fx-background-color: #FAF8F4;" +
                "-fx-border-color: #E7DED3;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 11;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #66594F;" +
                "-fx-prompt-text-fill: #AA9D91;";

        TextField[] girisAlanlari = {
                idAlani, adAlani, kategoriAlani, sureAlani,
                malzemeAdiAlani, miktarAlani,
                kisiSayisiAlani, hedefKisiAlani,
                gorselYoluAlani, aramaAlani
        };

        for (TextField alan : girisAlanlari) {
            alan.setStyle(alanStili);
        }

        birimSecimi.setStyle(alanStili);

        kategoriFiltre.setItems(
                FXCollections.observableArrayList(
                        "Tüm Kategoriler",
                        "Kahvaltı", "Çorba", "Ana Yemek",
                        "Tatlı", "Salata"
                )
        );

        kategoriFiltre.setValue("Tüm Kategoriler");
        kategoriFiltre.setMaxWidth(Double.MAX_VALUE);
        kategoriFiltre.setStyle(alanStili);
        kategoriFiltre.setOnAction(e -> yenile());

        // YENİ: Sıralama seçenekleri
        siralamaSecimi.setItems(
                FXCollections.observableArrayList(
                        "Ada göre A-Z",
                        "Ada göre Z-A",
                        "Süre: Kısa - Uzun",
                        "Süre: Uzun - Kısa",
                        "Kategoriye göre A-Z"
                )
        );

        siralamaSecimi.setValue("Ada göre A-Z");
        siralamaSecimi.setMaxWidth(Double.MAX_VALUE);
        siralamaSecimi.setStyle(alanStili);

        siralamaSecimi.setOnAction(e ->
                kataloguYenile(aramaAlani.getText())
        );

        yapilisAlani.setPrefRowCount(4);
        yapilisAlani.setWrapText(true);
        yapilisAlani.setStyle(alanStili);

        Button resimSecButonu = new Button("Resim Seç");
        butonStili(resimSecButonu, "#91A184");

        resimSecButonu.setOnAction(
                e -> resimDosyasiSec(pencere)
        );

        Button malzemeEkleButonu = new Button("Malzeme Ekle");
        Button malzemeSilButonu = new Button("Seçili Malzemeyi Sil");
        Button hesaplaButonu = new Button("Miktarları Hesapla");

        butonStili(malzemeEkleButonu, yesil);
        butonStili(malzemeSilButonu, "#C28D7B");
        butonStili(hesaplaButonu, "#91A184");

        malzemeEkleButonu.setOnAction(e -> tarifMalzemesiEkle());
        malzemeSilButonu.setOnAction(e -> tarifMalzemesiSil());
        hesaplaButonu.setOnAction(e -> miktarlariHesapla());

        Button ekleButonu = new Button("Tarif Ekle");
        Button guncelleButonu = new Button("Güncelle");
        Button silButonu = new Button("Sil");
        Button araButonu = new Button("Ara");

        Button tumunuGosterButonu = new Button("Tümünü Göster");
        Button temizleButonu = new Button("Alanları Temizle");

        Button sirayaEkleButonu =
                new Button("Seçili Tarifi Sıraya Ekle");

        Button siradakiTarifButonu =
                new Button("Sıradaki Tarifi Göster");

        butonStili(ekleButonu, "#829675");
        butonStili(guncelleButonu, "#A2AE91");
        butonStili(silButonu, "#C28D7B");
        butonStili(araButonu, "#829675");
        butonStili(tumunuGosterButonu, "#A99B87");
        butonStili(temizleButonu, "#B9AA98");

        butonStili(sirayaEkleButonu, "#829675");
        butonStili(siradakiTarifButonu, "#9AAB8C");

        ekleButonu.setOnAction(e -> ekle());
        guncelleButonu.setOnAction(e -> guncelle());
        silButonu.setOnAction(e -> sil());
        araButonu.setOnAction(e -> ara());

        sirayaEkleButonu.setOnAction(e -> tarifSirayaEkle());
        siradakiTarifButonu.setOnAction(e -> siradakiTarifiGoster());

        tumunuGosterButonu.setOnAction(e -> {

            aramaAlani.clear();
            kategoriFiltre.setValue("Tüm Kategoriler");

            sadeceFavoriler = false;

            if (favorileriGosterButonu != null) {
                favorileriGosterButonu.setText("♥ Favorilerim");
            }

            yenile();
        });

        temizleButonu.setOnAction(e -> temizle());

        resimGosterge.setFitWidth(300);
        resimGosterge.setFitHeight(200);
        resimGosterge.setPreserveRatio(true);
        resimGosterge.setSmooth(true);

        resimDurumEtiketi.setStyle(
                "-fx-text-fill: #95877A;" +
                "-fx-font-size: 12px;"
        );

        seciliTarifDetayAlani.setEditable(false);
        seciliTarifDetayAlani.setWrapText(true);
        seciliTarifDetayAlani.setPrefRowCount(10);
        seciliTarifDetayAlani.setStyle(
                "-fx-control-inner-background: #FAF7F2;" +
                "-fx-background-color: #FAF7F2;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #E8DCCF;" +
                "-fx-border-radius: 14;" +
                "-fx-border-width: 1.2;" +
                "-fx-padding: 12;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #65594F;"
        );

        tarifMalzemeListesi.setItems(gorunenMalzemeler);
        tarifMalzemeListesi.setPrefHeight(130);
        tarifMalzemeListesi.setStyle(
                "-fx-control-inner-background: #FAF8F4;" +
                "-fx-background-color: #FAF8F4;" +
                "-fx-border-color: #E7DED3;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;"
        );

        Label baslik = new Label("TARİF YÖNETİMİ");

        baslik.setStyle(
                "-fx-font-family: Georgia;" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + koyuYesil + ";"
        );

        Label aciklama = new Label(
                "Tariflerini oluştur, görsel ve yapılış ekle, kolayca yönet."
        );

        aciklama.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #95877A;"
        );

        // Banner
        StackPane banner = new StackPane();

        banner.setPrefHeight(150);
        banner.setMinHeight(150);
        banner.setMaxWidth(Double.MAX_VALUE);

        banner.setStyle(
                "-fx-background-color: linear-gradient(" +
                "to right, #64765B, #91A184, #B0B99A);" +
                "-fx-background-radius: 18;" +
                "-fx-border-radius: 18;" +
                "-fx-border-color: #D8DCCB;" +
                "-fx-border-width: 1.2;"
        );

        HBox motifler = new HBox(25);
        motifler.setAlignment(Pos.CENTER_RIGHT);
        motifler.setPadding(new Insets(0, 35, 0, 0));

        String[] motifSembolleri = {
                "✿", "❋", "❧", "✦", "❀", "✿"
        };

        for (String sembol : motifSembolleri) {

            Label motif = new Label(sembol);

            motif.setStyle(
                    "-fx-font-size: 38px;" +
                    "-fx-text-fill: #F3E8D7;" +
                    "-fx-opacity: 0.45;"
            );

            motifler.getChildren().add(motif);
        }

        VBox bannerYazilari = new VBox(
                8,
                new Label("Lezzetin En Güzel Hali"),
                new Label("Tariflerini keşfet, kendi mutfağını oluştur.")
        );

        bannerYazilari.setAlignment(Pos.CENTER_LEFT);
        bannerYazilari.setPadding(new Insets(0, 0, 0, 35));

        Label bannerBaslik =
                (Label) bannerYazilari.getChildren().get(0);

        bannerBaslik.setStyle(
                "-fx-font-family: Georgia;" +
                "-fx-font-size: 28px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #FFF9EF;"
        );

        Label bannerAltYazi =
                (Label) bannerYazilari.getChildren().get(1);

        bannerAltYazi.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #F3E8D7;"
        );

        StackPane.setAlignment(bannerYazilari, Pos.CENTER_LEFT);
        StackPane.setAlignment(motifler, Pos.CENTER_RIGHT);

        banner.getChildren().addAll(motifler, bannerYazilari);

        Label malzemeBasligi = baslikStili("Tarif Malzemeleri");
        Label onizlemeBasligi = baslikStili("Seçili Tarif");
        Label aramaBasligi = baslikStili("Tarif Sorgulama");
        Label listeBasligi = baslikStili("Yemek Kategorileri");

        // Favoriler
        favorileriGosterButonu = new Button("♥ Favorilerim");

        butonStili(favorileriGosterButonu, "#C47D83");
        favorileriGosterButonu.setMaxWidth(Double.MAX_VALUE);

        favorileriGosterButonu.setOnAction(e -> {

            sadeceFavoriler = !sadeceFavoriler;

            if (sadeceFavoriler) {
                favorileriGosterButonu.setText("♡ Tüm Tarifleri Göster");
            } else {
                favorileriGosterButonu.setText("♥ Favorilerim");
            }

            kataloguYenile(aramaAlani.getText());
        });

        // SOL SÜTUN
        HBox gorselSatiri = new HBox(
                8,
                gorselYoluAlani,
                resimSecButonu
        );

        gorselSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(gorselYoluAlani, Priority.ALWAYS);

        Label idBaslik = new Label("TARİF KODU");

        idBaslik.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #718265;"
        );

        idAlani.setPromptText("Tarif ID");

        idAlani.setStyle(
                "-fx-background-color: #FAF8F2;" +
                "-fx-border-color: #C8D3BE;" +
                "-fx-border-width: 1.3;" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;" +
                "-fx-padding: 11;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #526749;"
        );

        VBox idKarti = new VBox(7, idBaslik, idAlani);
        idKarti.setPadding(new Insets(12));

        idKarti.setStyle(
                "-fx-background-color: #F0F3EA;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #DCE4D4;" +
                "-fx-border-radius: 14;"
        );

        VBox alanlarKutusu = new VBox(
                10,
                idKarti,
                adAlani,
                kategoriAlani,
                sureAlani,
                gorselSatiri,
                yapilisAlani
        );

        HBox malzemeGirisSatiri = new HBox(
                8,
                malzemeAdiAlani,
                miktarAlani,
                birimSecimi
        );

        malzemeGirisSatiri.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow(malzemeAdiAlani, Priority.ALWAYS);
        HBox.setHgrow(miktarAlani, Priority.ALWAYS);

        VBox malzemeKutusu = new VBox(
                10,
                malzemeBasligi,
                malzemeGirisSatiri,
                malzemeEkleButonu,
                tarifMalzemeListesi,
                malzemeSilButonu
        );

        HBox kisiSatiri = new HBox(
                8,
                kisiSayisiAlani,
                hedefKisiAlani
        );

        kisiSatiri.setAlignment(Pos.CENTER_LEFT);

        VBox solKolon = new VBox(
                13,
                baslikStili("Tarif Bilgileri"),
                alanlarKutusu,
                malzemeKutusu,
                kisiSatiri,
                hesaplaButonu,
                new HBox(8, ekleButonu, guncelleButonu),
                new HBox(8, silButonu, temizleButonu)
        );

        solKolon.setPadding(new Insets(20));
        solKolon.setStyle(kartStili());
        solKolon.setPrefWidth(350);
        solKolon.setMinWidth(320);

        // ORTA SÜTUN
        Label seciliUstYazi = new Label("TARİF DETAYLARI");

        seciliUstYazi.setStyle(
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #A28B78;"
        );

        Label seciliAltYazi = new Label(
                "Seçtiğin tarifin bütün bilgileri burada."
        );

        seciliAltYazi.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: #95877A;"
        );

        VBox seciliBaslikKutusu = new VBox(
                5,
                seciliUstYazi,
                onizlemeBasligi,
                seciliAltYazi
        );

        VBox resimKutusu = new VBox(
                9,
                resimGosterge,
                resimDurumEtiketi
        );

        resimKutusu.setAlignment(Pos.CENTER);
        resimKutusu.setPadding(new Insets(12));

        resimKutusu.setStyle(
                "-fx-background-color: #F5F0E9;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #E9DED2;" +
                "-fx-border-radius: 15;"
        );

        sonGoruntulenenEtiketi.setWrapText(true);

        sonGoruntulenenEtiketi.setStyle(
                "-fx-background-color: #EDF1E7;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 11;" +
                "-fx-text-fill: #627454;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        kuyrukDurumEtiketi.setWrapText(true);

        kuyrukDurumEtiketi.setStyle(
                "-fx-background-color: #F5EDE8;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 11;" +
                "-fx-text-fill: #967765;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        VBox ortaKolon = new VBox(
                13,
                seciliBaslikKutusu,
                resimKutusu,
                seciliTarifDetayAlani,
                baslikStili("Son Görüntülenen Tarif"),
                sonGoruntulenenEtiketi,
                baslikStili("Tarif Görüntüleme Sırası"),
                kuyrukDurumEtiketi,
                sirayaEkleButonu,
                siradakiTarifButonu
        );

        ortaKolon.setPadding(new Insets(20));
        ortaKolon.setStyle(kartStili());
        ortaKolon.setPrefWidth(350);
        ortaKolon.setMinWidth(320);

        // SAĞ SÜTUN
        kategoriFiltre.setPrefHeight(43);
        aramaAlani.setPrefHeight(43);
        araButonu.setPrefHeight(43);

        kategoriFiltre.setStyle(
                "-fx-background-color: #F1F1EA;" +
                "-fx-border-color: #DDE1D4;" +
                "-fx-border-radius: 11;" +
                "-fx-background-radius: 11;" +
                "-fx-padding: 5;" +
                "-fx-font-size: 12px;"
        );

        aramaAlani.setStyle(
                "-fx-background-color: #FAF7F2;" +
                "-fx-border-color: #E7DCD1;" +
                "-fx-border-radius: 11;" +
                "-fx-background-radius: 11;" +
                "-fx-padding: 12;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #66594F;"
        );

        butonStili(araButonu, "#91A184");

        HBox aramaSatiri = new HBox(
                9,
                kategoriFiltre,
                aramaAlani,
                araButonu
        );

        aramaSatiri.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow(kategoriFiltre, Priority.ALWAYS);
        HBox.setHgrow(aramaAlani, Priority.ALWAYS);

        Label aramaAciklama = new Label(
                "Tarif adı veya ID yazarak aradığınız tarifi bulun."
        );

        aramaAciklama.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-text-fill: #998B7E;"
        );

        tumunuGosterButonu.setMaxWidth(Double.MAX_VALUE);
        butonStili(tumunuGosterButonu, "#B6A995");

        Label siralamaBasligi = new Label("Tarifleri Sırala");

        siralamaBasligi.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #718265;"
        );

        VBox aramaKarti = new VBox(
                12,
                aramaBasligi,
                aramaAciklama,
                aramaSatiri,
                siralamaBasligi,
                siralamaSecimi,
                tumunuGosterButonu,
                favorileriGosterButonu
        );

        aramaKarti.setPadding(new Insets(19));

        aramaKarti.setStyle(
                "-fx-background-color: #F8F5F0;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #E9DED3;" +
                "-fx-border-radius: 18;" +
                "-fx-effect: dropshadow(gaussian, #8B79661A, 10, 0.10, 0, 3);"
        );

        VBox listeKarti = new VBox(
                14,
                listeBasligi,
                katalogAlani
        );

        listeKarti.setPadding(new Insets(19));

        listeKarti.setStyle(
                "-fx-background-color: #FFFCF8;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #EDE5DB;" +
                "-fx-border-radius: 18;" +
                "-fx-effect: dropshadow(gaussian, #8B79661A, 10, 0.10, 0, 3);"
        );

        VBox sagKolon = new VBox(16, aramaKarti, listeKarti);

        sagKolon.setPrefWidth(550);
        sagKolon.setMinWidth(450);

        ScrollPane solScroll = new ScrollPane(solKolon);
        ScrollPane ortaScroll = new ScrollPane(ortaKolon);
        ScrollPane sagScroll = new ScrollPane(sagKolon);

        solScroll.setFitToWidth(true);
        ortaScroll.setFitToWidth(true);
        sagScroll.setFitToWidth(true);

        solScroll.setStyle(
                "-fx-background: transparent;" +
                "-fx-background-color: transparent;"
        );

        ortaScroll.setStyle(
                "-fx-background: transparent;" +
                "-fx-background-color: transparent;"
        );

        sagScroll.setStyle(
                "-fx-background: transparent;" +
                "-fx-background-color: transparent;"
        );

        HBox yatayDuzen = new HBox(
                15,
                solScroll,
                ortaScroll,
                sagScroll
        );

        HBox.setHgrow(solScroll, Priority.ALWAYS);
        HBox.setHgrow(ortaScroll, Priority.ALWAYS);
        HBox.setHgrow(sagScroll, Priority.ALWAYS);

        yatayDuzen.setPadding(new Insets(15));
        yatayDuzen.setBackground(Background.EMPTY);

        VBox anaDuzen = new VBox(
                15,
                ustSatir,
                baslik,
                aciklama,
                banner,
                yatayDuzen
        );

        anaDuzen.setPadding(new Insets(20));

        String arkaPlanYolu = kapakResmiBul();

        if (arkaPlanYolu != null) {

            try {

                Image arkaPlanResmi = new Image(
                        new File(arkaPlanYolu).toURI().toString()
                );

                if (!arkaPlanResmi.isError()) {

                    BackgroundImage arkaPlanGorseli =
                            new BackgroundImage(
                                    arkaPlanResmi,
                                    BackgroundRepeat.NO_REPEAT,
                                    BackgroundRepeat.NO_REPEAT,
                                    BackgroundPosition.CENTER,
                                    new BackgroundSize(
                                            100,
                                            100,
                                            true,
                                            true,
                                            false,
                                            true
                                    )
                            );

                    anaDuzen.setBackground(
                            new Background(arkaPlanGorseli)
                    );

                } else {

                    anaDuzen.setStyle(
                            "-fx-background-color: " + arkaPlan + ";"
                    );
                }

            } catch (Exception ex) {

                System.out.println(
                        "Arka plan yüklenemedi: " + ex.getMessage()
                );

                anaDuzen.setStyle(
                        "-fx-background-color: " + arkaPlan + ";"
                );
            }

        } else {

            anaDuzen.setStyle(
                    "-fx-background-color: " + arkaPlan + ";"
            );
        }

        VBox.setVgrow(yatayDuzen, Priority.ALWAYS);

        yenile();

        Scene scene = new Scene(anaDuzen, 1450, 850);

        pencere.setScene(scene);
        pencere.setMinWidth(1100);
        pencere.setMinHeight(700);
        pencere.show();
    }

    // =====================================================
    // STACK
    // =====================================================

    private void sonGoruntulenenTarifeEkle(String tarifAdi) {

        if (tarifAdi == null || tarifAdi.isBlank()) {
            return;
        }

        String tepedekiTarif = sonGoruntulenenler.tepeyiGoster();

        if (!tarifAdi.equals(tepedekiTarif)) {
            sonGoruntulenenler.ekle(tarifAdi);
        }

        sonGoruntulenenEtiketi.setText(
                "En son görüntülenen: "
                + sonGoruntulenenler.tepeyiGoster()
                + "\nStack eleman sayısı: "
                + sonGoruntulenenler.boyut()
        );
    }

    // =====================================================
    // QUEUE
    // =====================================================

    private void tarifSirayaEkle() {

        String tarifAdi = adAlani.getText().trim();

        if (tarifAdi.isEmpty()) {
            uyar("Önce katalogdan bir tarif seçin.");
            return;
        }

        Tarif tarif = tarifListesi.adaGoreAra(tarifAdi);

        if (tarif == null) {
            uyar("Seçili tarif bulunamadı.");
            return;
        }

        tarifGoruntulemeKuyrugu.ekle(tarifAdi);

        kuyrukDurumEtiketi.setText(
                "Kuyruğa eklendi: " + tarifAdi
                + "\nBekleyen tarif sayısı: "
                + tarifGoruntulemeKuyrugu.boyut()
        );

        mesaj("Tarif görüntüleme sırasına eklendi.");
    }

    private void siradakiTarifiGoster() {

        if (tarifGoruntulemeKuyrugu.bosMu()) {

            kuyrukDurumEtiketi.setText(
                    "Görüntüleme kuyruğu boş."
            );

            uyar("Gösterilecek sıradaki tarif bulunmuyor.");
            return;
        }

        String tarifAdi = tarifGoruntulemeKuyrugu.cikar();

        Tarif tarif = tarifListesi.adaGoreAra(tarifAdi);

        if (tarif == null) {

            kuyrukDurumEtiketi.setText(
                    "Tarif bulunamadı. Kalan sıra: "
                    + tarifGoruntulemeKuyrugu.boyut()
            );

            uyar("Sıradaki tarif artık kayıtlı değil.");
            return;
        }

        seciliSatiriYukle(tarifAdi);

        kuyrukDurumEtiketi.setText(
                "Son gösterilen: " + tarifAdi
                + "\nKalan tarif sayısı: "
                + tarifGoruntulemeKuyrugu.boyut()
        );
    }

    // =====================================================
    // RASTGELE TARİF
    // =====================================================

    private void rastgeleTarifOner() {

        ArrayList<Tarif> tarifler = new ArrayList<>();

        for (String satir : tarifListesi.satirlariGetir()) {

            if (!satir.startsWith("T;")) {
                continue;
            }

            String[] bilgiler = satir.split(";", -1);

            if (bilgiler.length < 2) {
                continue;
            }

            try {

                int id = Integer.parseInt(bilgiler[1]);

                Tarif tarif = tarifListesi.ara(id);

                if (tarif != null) {
                    tarifler.add(tarif);
                }

            } catch (NumberFormatException ignored) {
                // Hatalı kayıt atlanır.
            }
        }

        if (tarifler.isEmpty()) {
            uyar("Önerilecek tarif bulunamadı.");
            return;
        }

        int rastgeleIndex = rastgele.nextInt(tarifler.size());
        Tarif secilenTarif = tarifler.get(rastgeleIndex);

        seciliSatiriYukle(secilenTarif.getAd());

        Stage oneripenceresi = new Stage();

        oneripenceresi.setTitle("Bugünün Tarif Önerisi");
        oneripenceresi.setResizable(false);

        VBox anaKutu = new VBox(16);
        anaKutu.setAlignment(Pos.CENTER);
        anaKutu.setPadding(new Insets(30, 35, 30, 35));

        anaKutu.setStyle(
                "-fx-background-color: #FFFCF7;" +
                "-fx-background-radius: 22;" +
                "-fx-border-color: #E7DCCE;" +
                "-fx-border-radius: 22;" +
                "-fx-border-width: 1.5;"
        );

        Label motif = new Label("✿   ❋   ✿");

        motif.setStyle(
                "-fx-font-size: 25px;" +
                "-fx-text-fill: #91A184;"
        );

        Label ustBaslik = new Label("BUGÜN MUTFAĞINDA");

        ustBaslik.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #A58D78;"
        );

        Label baslik = new Label("Sana Özel Tarif Önerisi");

        baslik.setStyle(
                "-fx-font-family: Georgia;" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #40563A;"
        );

        VBox tarifKarti = new VBox(10);
        tarifKarti.setAlignment(Pos.CENTER);
        tarifKarti.setPadding(new Insets(23));
        tarifKarti.setMaxWidth(330);

        tarifKarti.setStyle(
                "-fx-background-color: #EEF2E8;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #DCE5D4;" +
                "-fx-border-radius: 18;"
        );

        Label tarifIkonu = new Label("🍽");

        tarifIkonu.setStyle("-fx-font-size: 36px;");

        Label tarifAdi = new Label(secilenTarif.getAd());

        tarifAdi.setWrapText(true);
        tarifAdi.setAlignment(Pos.CENTER);

        tarifAdi.setStyle(
                "-fx-font-family: Georgia;" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #40563A;"
        );

        Label kategori = new Label(
                "✧  " + secilenTarif.getKategori() + "  ✧"
        );

        kategori.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #829675;" +
                "-fx-font-weight: bold;"
        );

        tarifKarti.getChildren().addAll(
                tarifIkonu,
                tarifAdi,
                kategori
        );

        Label sure = new Label(
                "◷   Hazırlama Süresi: "
                + secilenTarif.getSureDk() + " dakika"
        );

        sure.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #806F60;" +
                "-fx-font-weight: bold;"
        );

        Label aciklama = new Label(
                "Bugün mutfağında yeni bir lezzete yer aç!"
        );

        aciklama.setWrapText(true);

        aciklama.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: #A09285;"
        );

        Button inceleButonu = new Button("Tarifi İncele  →");
        Button kapatButonu = new Button("Kapat");

        butonStili(inceleButonu, "#647A50");
        butonStili(kapatButonu, "#B7A18D");

        inceleButonu.setPrefWidth(160);
        kapatButonu.setPrefWidth(100);

        inceleButonu.setOnAction(e -> oneripenceresi.close());
        kapatButonu.setOnAction(e -> oneripenceresi.close());

        HBox butonlar = new HBox(
                12,
                inceleButonu,
                kapatButonu
        );

        butonlar.setAlignment(Pos.CENTER);

        anaKutu.getChildren().addAll(
                motif,
                ustBaslik,
                baslik,
                tarifKarti,
                sure,
                aciklama,
                butonlar
        );

        Scene sahne = new Scene(anaKutu, 440, 510);

        oneripenceresi.setScene(sahne);
        oneripenceresi.showAndWait();
    }

    // =====================================================
    // TARİF MALZEMELERİ
    // =====================================================

    private void tarifMalzemesiEkle() {

        try {

            String ad = malzemeAdiAlani.getText().trim();

            double miktar = Double.parseDouble(
                    miktarAlani.getText().trim().replace(",", ".")
            );

            String birim = birimSecimi.getValue();

            if (ad.isEmpty() || miktar <= 0 || birim == null) {
                uyar("Malzeme adı, miktar ve birim girin.");
                return;
            }

            for (TarifMalzemesi mevcut : tarifMalzemeleri) {

                if (mevcut.getAd().equalsIgnoreCase(ad)) {
                    uyar("Bu malzeme tarifte zaten bulunuyor.");
                    return;
                }
            }

            tarifMalzemeleri.add(
                    new TarifMalzemesi(ad, miktar, birim)
            );

            malzemeListesiniYenile();

            malzemeAdiAlani.clear();
            miktarAlani.clear();
            birimSecimi.setValue("Adet");

        } catch (NumberFormatException e) {
            uyar("Miktar sayısal bir değer olmalıdır.");
        }
    }

    private void tarifMalzemesiSil() {

        int secilen =
                tarifMalzemeListesi.getSelectionModel()
                        .getSelectedIndex();

        if (secilen < 0 || secilen >= tarifMalzemeleri.size()) {
            uyar("Önce silmek istediğiniz malzemeyi seçin.");
            return;
        }

        tarifMalzemeleri.remove(secilen);
        malzemeListesiniYenile();
    }

    private void malzemeListesiniYenile() {

        gorunenMalzemeler.clear();

        for (TarifMalzemesi malzeme : tarifMalzemeleri) {

            gorunenMalzemeler.add(
                    malzeme.getAd() + " - "
                    + malzeme.getMiktar() + " "
                    + malzeme.getBirim()
            );
        }
    }

    private String malzemeMetniOlustur() {

        return tarifMalzemeleri.stream()
                .map(TarifMalzemesi::getAd)
                .collect(Collectors.joining(","));
    }

    private void miktarlariHesapla() {

        try {

            int temelKisi = Integer.parseInt(
                    kisiSayisiAlani.getText().trim()
            );

            int hedefKisi = Integer.parseInt(
                    hedefKisiAlani.getText().trim()
            );

            if (temelKisi <= 0 || hedefKisi <= 0) {
                uyar("Kişi sayısı sıfırdan büyük olmalıdır.");
                return;
            }

            if (tarifMalzemeleri.isEmpty()) {
                uyar("Hesaplama için tarif malzemelerini ekleyin.");
                return;
            }

            StringBuilder sonuc = new StringBuilder();

            sonuc.append("Tarif: ")
                    .append(adAlani.getText())
                    .append("\nOrijinal kişi sayısı: ")
                    .append(temelKisi)
                    .append("\nHazırlanacak kişi sayısı: ")
                    .append(hedefKisi)
                    .append("\n\nGerekli malzemeler:\n");

            for (TarifMalzemesi malzeme : tarifMalzemeleri) {

                double yeniMiktar =
                        malzeme.getMiktar() * hedefKisi / temelKisi;

                sonuc.append("- ")
                        .append(malzeme.getAd())
                        .append(": ")
                        .append(yeniMiktar)
                        .append(" ")
                        .append(malzeme.getBirim())
                        .append("\n");
            }

            seciliTarifDetayAlani.setText(sonuc.toString());

        } catch (NumberFormatException e) {
            uyar("Kişi sayıları tam sayı olmalıdır.");
        }
    }

    // =====================================================
    // RESİM İŞLEMLERİ
    // =====================================================

    private void resimDosyasiSec(Stage pencere) {

        FileChooser secici = new FileChooser();
        secici.setTitle("Yemek Görseli Seç");

        secici.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter(
                        "Resim Dosyaları",
                        "*.png", "*.jpg", "*.jpeg", "*.gif"
                )
        );

        File secilenDosya = secici.showOpenDialog(pencere);

        if (secilenDosya != null) {

            String yol = secilenDosya.toURI().toString();

            gorselYoluAlani.setText(yol);
            resmiGoster(yol);
        }
    }

    private void resmiGoster(String yol) {

        if (yol == null || yol.isBlank()) {

            resimGosterge.setImage(null);
            resimDurumEtiketi.setText("Görsel seçilmedi");
            return;
        }

        try {

            Image img;

            if (yol.startsWith("http") || yol.startsWith("file:")) {
                img = new Image(yol);
            } else {

                File dosyaObj = new File(yol);

                if (!dosyaObj.exists()) {

                    resimGosterge.setImage(null);

                    resimDurumEtiketi.setText(
                            "Görsel bulunamadı: " + yol
                    );

                    return;
                }

                img = new Image(dosyaObj.toURI().toString());
            }

            if (img.isError()) {

                resimGosterge.setImage(null);
                resimDurumEtiketi.setText("Görsel yüklenemedi.");

            } else {

                resimGosterge.setImage(img);
                resimDurumEtiketi.setText("Görsel yüklendi");
            }

        } catch (Exception ex) {

            resimGosterge.setImage(null);

            resimDurumEtiketi.setText(
                    "Görsel hatası: " + ex.getMessage()
            );
        }
    }

    // =====================================================
    // SEÇİLEN TARİFİ YÜKLEME
    // =====================================================

    private void seciliSatiriYukle(String secilen) {

        Tarif t = tarifListesi.adaGoreAra(secilen);

        if (t == null) {
            return;
        }

        sonGoruntulenenTarifeEkle(t.getAd());

        idAlani.setText(String.valueOf(t.getId()));
        adAlani.setText(t.getAd());
        kategoriAlani.setText(t.getKategori());
        sureAlani.setText(String.valueOf(t.getSureDk()));

        kisiSayisiAlani.setText(String.valueOf(t.getKisiSayisi()));
        hedefKisiAlani.setText(String.valueOf(t.getKisiSayisi()));

        tarifMalzemeleri.clear();

        for (TarifMalzemesi malzeme : t.getTarifMalzemeleri()) {

            tarifMalzemeleri.add(
                    new TarifMalzemesi(
                            malzeme.getAd(),
                            malzeme.getMiktar(),
                            malzeme.getBirim()
                    )
            );
        }

        malzemeListesiniYenile();

        String yapilis =
                t.getYapilis() == null ? "" : t.getYapilis();

        String yol =
                t.getGorselYolu() == null ? "" : t.getGorselYolu();

        yapilisAlani.setText(yapilis);
        gorselYoluAlani.setText(yol);

        if (yol.isBlank()) {

            String otomatikYol = tarifResmiBul(t.getAd());

            if (otomatikYol == null) {
                otomatikYol = kategoriResmiBul(t.getKategori());
            }

            resmiGoster(otomatikYol);

        } else {

            resmiGoster(yol);
        }

        StringBuilder detay = new StringBuilder();

        detay.append("Yemek: ")
                .append(t.getAd())
                .append(" (")
                .append(t.getKategori())
                .append(" - ")
                .append(t.getSureDk())
                .append(" dk)\n")
                .append("Kişi sayısı: ")
                .append(t.getKisiSayisi())
                .append("\n\nMalzemeler:\n");

        if (t.getTarifMalzemeleri().isEmpty()) {

            detay.append(t.getMalzemeler());

        } else {

            for (TarifMalzemesi malzeme : t.getTarifMalzemeleri()) {

                detay.append("- ")
                        .append(malzeme.getAd())
                        .append(": ")
                        .append(malzeme.getMiktar())
                        .append(" ")
                        .append(malzeme.getBirim())
                        .append("\n");
            }
        }

        detay.append("\nYapılışı:\n")
                .append(
                        yapilis.isBlank()
                                ? "Yapılış bilgisi girilmemiş."
                                : yapilis
                );

        seciliTarifDetayAlani.setText(detay.toString());
    }

    // =====================================================
    // TASARIM YARDIMCI METOTLARI
    // =====================================================

    private Label baslikStili(String metin) {

        Label label = new Label(metin);

        label.setStyle(
                "-fx-font-family: 'Segoe UI';" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #586B50;"
        );

        return label;
    }

    private String kartStili() {

        return "-fx-background-color: #FFFCF8;" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: #EDE5DB;" +
                "-fx-border-radius: 20;" +
                "-fx-border-width: 1;" +
                "-fx-effect: dropshadow(gaussian, #8B79661A, 12, 0.10, 0, 4);";
    }

    private void butonStili(Button buton, String renk) {

        buton.setStyle(
                "-fx-background-color: " + renk + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 11;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-cursor: hand;"
        );
    }

    // =====================================================
    // MALZEME KONTROLÜ
    // =====================================================

    private void malzemeleriKontrolEt(String malzemeMetni) {

        if (malzemeMetni == null || malzemeMetni.isBlank()) {
            return;
        }

        for (String malzemeAdi : malzemeMetni.split(",")) {

            malzemeAdi = malzemeAdi.trim();

            if (!malzemeAdi.isEmpty()
                    && malzemeListesi.adaGoreAra(malzemeAdi) == null) {

                malzemeListesi.ekle(
                        new Malzeme(
                                malzemeListesi.yeniIdBul(),
                                malzemeAdi,
                                1,
                                "Adet"
                        )
                );
            }
        }
    }

    // =====================================================
    // TARİF EKLEME
    // =====================================================

    private void ekle() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());
            int sure = Integer.parseInt(sureAlani.getText().trim());

            int kisi = Integer.parseInt(kisiSayisiAlani.getText().trim());

            if (tarifListesi.ara(id) != null) {
                uyar("Bu ID zaten kullanılıyor.");
                return;
            }

            String tarifAdi = adAlani.getText().trim();
            String kategori = kategoriAlani.getText().trim();

            String malzemeMetni = malzemeMetniOlustur();

            String gorselYolu = gorselYoluAlani.getText().trim();
            String yapilis = yapilisAlani.getText().trim();

            if (tarifAdi.isEmpty()
                    || kategori.isEmpty()
                    || tarifMalzemeleri.isEmpty()
                    || sure <= 0
                    || kisi <= 0) {

                uyar("Tarif bilgilerini ve en az bir malzemeyi girin.");
                return;
            }

            Tarif tarif = new Tarif(
                    id,
                    tarifAdi,
                    kategori,
                    sure,
                    malzemeMetni,
                    yapilis,
                    gorselYolu
            );

            tarif.setKisiSayisi(kisi);

            tarif.setTarifMalzemeleri(
                    new ArrayList<>(tarifMalzemeleri)
            );

            tarifListesi.ekle(tarif);

            malzemeleriKontrolEt(malzemeMetni);

            kaydet();
            yenile();

            seciliTarifDetayAlani.setText(
                    "Tarif başarıyla eklendi: " + tarifAdi
            );

            temizle();

            mesaj("Tarif ve malzemeleri başarıyla eklendi.");

        } catch (NumberFormatException e) {

            uyar("ID, süre ve kişi sayısı sayısal olmalıdır.");
        }
    }

    // =====================================================
    // TARİF GÜNCELLEME
    // =====================================================

    private void guncelle() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());
            int sure = Integer.parseInt(sureAlani.getText().trim());

            int kisi = Integer.parseInt(kisiSayisiAlani.getText().trim());

            Tarif mevcut = tarifListesi.ara(id);

            if (mevcut == null) {
                uyar("Bu ID ile tarif bulunamadı.");
                return;
            }

            String tarifAdi = adAlani.getText().trim();
            String kategori = kategoriAlani.getText().trim();

            String malzemeMetni =
                    tarifMalzemeleri.isEmpty()
                            ? mevcut.getMalzemeler()
                            : malzemeMetniOlustur();

            String gorselYolu = gorselYoluAlani.getText().trim();
            String yapilis = yapilisAlani.getText().trim();

            if (tarifAdi.isEmpty()
                    || kategori.isEmpty()
                    || sure <= 0
                    || kisi <= 0) {

                uyar("Lütfen tarif bilgilerini doğru doldurun.");
                return;
            }

            Tarif yeni = new Tarif(
                    id,
                    tarifAdi,
                    kategori,
                    sure,
                    malzemeMetni,
                    yapilis,
                    gorselYolu
            );

            yeni.setKisiSayisi(kisi);

            yeni.setTarifMalzemeleri(
                    !tarifMalzemeleri.isEmpty()
                            ? new ArrayList<>(tarifMalzemeleri)
                            : new ArrayList<>(mevcut.getTarifMalzemeleri())
            );

            tarifListesi.guncelle(yeni);

            malzemeleriKontrolEt(malzemeMetni);

            kaydet();
            yenile();

            seciliTarifDetayAlani.setText(
                    "Tarif başarıyla güncellendi: " + tarifAdi
            );

            temizle();

            mesaj("Tarif başarıyla güncellendi.");

        } catch (NumberFormatException e) {

            uyar("ID, süre ve kişi sayısı sayısal olmalıdır.");
        }
    }

    // =====================================================
    // TARİF SİLME
    // =====================================================

    private void sil() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());

            if (tarifListesi.sil(id)) {

                favoriler.remove(id);
                favorileriKaydet();

                kaydet();
                yenile();
                temizle();

                resmiGoster("");
                seciliTarifDetayAlani.clear();

                mesaj("Tarif başarıyla silindi.");

            } else {

                uyar("Bu ID ile tarif bulunamadı.");
            }

        } catch (NumberFormatException e) {

            uyar("Silmek için geçerli bir ID girin.");
        }
    }

    // =====================================================
    // TARİF ARAMA
    // =====================================================

    private void ara() {

        String aranan = aramaAlani.getText().trim();

        if (aranan.isEmpty()) {
            uyar("Lütfen arama bilgisi girin.");
            return;
        }

        int bulunan = kataloguYenile(aranan);

        if (bulunan == 0) {
            uyar("Aranan tarif bulunamadı.");
        }
    }

    // =====================================================
    // DOSYAYA KAYDETME
    // =====================================================

    private void kaydet() {

        ArrayList<String> kayitlar = new ArrayList<>();

        kayitlar.addAll(tarifListesi.satirlariGetir());
        kayitlar.addAll(malzemeListesi.satirlariGetir());

        dosya.dosyayaYaz(kayitlar);
    }

    // =====================================================
    // ALANLARI TEMİZLEME
    // =====================================================

    private void temizle() {

        idAlani.clear();
        adAlani.clear();
        kategoriAlani.clear();
        sureAlani.clear();
        gorselYoluAlani.clear();
        yapilisAlani.clear();
        aramaAlani.clear();

        malzemeAdiAlani.clear();
        miktarAlani.clear();

        birimSecimi.setValue("Adet");

        kisiSayisiAlani.setText("2");
        hedefKisiAlani.setText("2");

        tarifMalzemeleri.clear();
        malzemeListesiniYenile();
    }

    // =====================================================
    // KATEGORİ VE RESİM YARDIMCI METOTLARI
    // =====================================================

    private String duzenleKategori(String kategori) {

        if (kategori == null) {
            return "";
        }

        return kategori.toLowerCase()
                .replace("ı", "i")
                .replace("ş", "s")
                .replace("ç", "c")
                .replace("ğ", "g")
                .replace("ü", "u")
                .replace("ö", "o")
                .trim();
    }

    private String tarifResmiBul(String ad) {

        if (ad == null || ad.isBlank()) {
            return null;
        }

        String dosyaAdi = ad.toLowerCase()
                .replace("ı", "i")
                .replace("ğ", "g")
                .replace("ü", "u")
                .replace("ş", "s")
                .replace("ö", "o")
                .replace("ç", "c")
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_+|_+$", "");

        for (String uzanti : new String[]{".jpg", ".jpeg", ".png"}) {

            File resimDosyasi =
                    new File("resimler/" + dosyaAdi + uzanti);

            if (resimDosyasi.exists()) {
                return resimDosyasi.getPath();
            }
        }

        return null;
    }

    private String kategoriResmiBul(String kategori) {

        String k = duzenleKategori(kategori);
        String dosyaAdi = "";

        if (k.contains("kahvalti")) {
            dosyaAdi = "kahvalti";
        } else if (k.contains("corba")) {
            dosyaAdi = "corba";
        } else if (k.contains("ana yemek")) {
            dosyaAdi = "anayemek";
        } else if (k.contains("tatli")) {
            dosyaAdi = "tatli";
        } else if (k.contains("salata")) {
            dosyaAdi = "salata";
        }

        if (dosyaAdi.isEmpty()) {
            return null;
        }

        File resimDosyasi =
                new File("resimler/" + dosyaAdi + ".jpg");

        if (resimDosyasi.exists()) {
            return resimDosyasi.getPath();
        }

        for (String uzanti : new String[]{".png", ".jpeg"}) {

            File alternatif =
                    new File("resimler/" + dosyaAdi + uzanti);

            if (alternatif.exists()) {
                return alternatif.getPath();
            }
        }

        return null;
    }

    private String kapakResmiBul() {

        String[] dosyalar = {
                "resimler/kapak.jpg",
                "resimler/kapak.jpeg",
                "resimler/kapak.png",
                "resimler/banner.jpg",
                "resimler/yemekler.jpg",
                "resimler/ana_yemek.jpg",
                "resimler/kahvalti.jpg",
                "resimler/tatli.jpg"
        };

        for (String yol : dosyalar) {

            File resimDosyasi = new File(yol);

            if (resimDosyasi.exists()) {
                return resimDosyasi.getPath();
            }
        }

        return null;
    }

    // =====================================================
    // TARİF LİSTESİNİ YENİLEME
    // =====================================================

    private void yenile() {
        kataloguYenile("");
    }

    // =====================================================
    // YENİ: SIRALAMA VE KATALOG
    // =====================================================

    private int kataloguYenile(String aranan) {

        katalogAlani.getChildren().clear();

        ArrayList<Tarif> tarifler = new ArrayList<>();

        for (String satir : tarifListesi.satirlariGetir()) {

            if (!satir.startsWith("T;")) {
                continue;
            }

            String[] bilgiler = satir.split(";", -1);

            if (bilgiler.length < 4) {
                continue;
            }

            try {

                int id = Integer.parseInt(bilgiler[1]);
                String ad = bilgiler[2];

                if (aranan != null && !aranan.isBlank()
                        && !ad.toLowerCase().contains(aranan.toLowerCase())
                        && !String.valueOf(id).equals(aranan)) {
                    continue;
                }

                if (sadeceFavoriler && !favoriler.contains(id)) {
                    continue;
                }

                Tarif tarif = tarifListesi.ara(id);

                if (tarif != null) {
                    tarifler.add(tarif);
                }

            } catch (NumberFormatException ex) {
                // Hatalı kayıt atlanır.
            }
        }

        String secim = siralamaSecimi.getValue();

        if (secim == null) {
            secim = "Ada göre A-Z";
        }

        switch (secim) {

            case "Ada göre A-Z":
                tarifler.sort(
                        (a, b) -> a.getAd().compareToIgnoreCase(b.getAd())
                );
                break;

            case "Ada göre Z-A":
                tarifler.sort(
                        (a, b) -> b.getAd().compareToIgnoreCase(a.getAd())
                );
                break;

            case "Süre: Kısa - Uzun":
                tarifler.sort(
                        (a, b) -> Integer.compare(
                                a.getSureDk(), b.getSureDk()
                        )
                );
                break;

            case "Süre: Uzun - Kısa":
                tarifler.sort(
                        (a, b) -> Integer.compare(
                                b.getSureDk(), a.getSureDk()
                        )
                );
                break;

            case "Kategoriye göre A-Z":
                tarifler.sort((a, b) -> {

                    int sonuc = a.getKategori().compareToIgnoreCase(
                            b.getKategori()
                    );

                    if (sonuc == 0) {
                        return a.getAd().compareToIgnoreCase(b.getAd());
                    }

                    return sonuc;
                });
                break;
        }

        String[] kategoriler = {
                "Kahvaltı", "Çorba", "Ana Yemek", "Tatlı", "Salata"
        };

        if ("Kategoriye göre A-Z".equals(secim)) {
            Arrays.sort(kategoriler, String.CASE_INSENSITIVE_ORDER);
        }

        String secilenKategori = kategoriFiltre.getValue();

        int toplam = 0;

        for (String kategori : kategoriler) {

            if (secilenKategori != null
                    && !secilenKategori.equals("Tüm Kategoriler")
                    && !duzenleKategori(kategori).equals(
                            duzenleKategori(secilenKategori))) {
                continue;
            }

            Label kategoriBasligi = baslikStili(kategori);

            FlowPane kartlar = new FlowPane();

            kartlar.setHgap(15);
            kartlar.setVgap(15);
            kartlar.setPrefWrapLength(400);

            int kategoriSayisi = 0;

            for (Tarif tarif : tarifler) {

                if (!duzenleKategori(tarif.getKategori())
                        .equals(duzenleKategori(kategori))) {
                    continue;
                }

                kartlar.getChildren().add(tarifKartiOlustur(tarif));
                kategoriSayisi++;
            }

            if (kategoriSayisi > 0) {

                VBox kategoriBolumu = new VBox(
                        12,
                        kategoriBasligi,
                        kartlar
                );

                kategoriBolumu.setPadding(
                        new Insets(10, 0, 10, 0)
                );

                katalogAlani.getChildren().add(kategoriBolumu);

                toplam += kategoriSayisi;
            }
        }

        if (toplam == 0) {

            Label bosMesaj = new Label(
                    sadeceFavoriler
                            ? "Henüz favori tarif eklemediniz."
                            : "Bu kategoride tarif bulunamadı."
            );

            bosMesaj.setStyle(
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: #95877A;"
            );

            katalogAlani.getChildren().add(bosMesaj);
        }

        return toplam;
    }

    // =====================================================
    // KATEGORİYE GÖRE TARİF KARTI RENGİ
    // =====================================================

    private String kategoriRengi(String kategori) {

        String k = duzenleKategori(kategori);

        if (k.contains("kahvalti")) {
            return "#F7EEDC";
        }

        if (k.contains("corba")) {
            return "#F3E8DF";
        }

        if (k.contains("ana yemek")) {
            return "#E9EFE3";
        }

        if (k.contains("tatli")) {
            return "#F4E8EC";
        }

        if (k.contains("salata")) {
            return "#E7EFE7";
        }

        return "#FFFDF8";
    }

    // =====================================================
    // TARİF KARTI OLUŞTURMA
    // =====================================================

    private VBox tarifKartiOlustur(Tarif tarif) {

        VBox kart = new VBox(8);

        kart.setAlignment(Pos.CENTER);
        kart.setPrefWidth(165);
        kart.setMinWidth(165);
        kart.setMaxWidth(165);
        kart.setPadding(new Insets(10));

        String renk = kategoriRengi(tarif.getKategori());

        kart.setStyle(
                "-fx-background-color: " + renk + ";" +
                "-fx-background-radius: 17;" +
                "-fx-border-color: derive(" + renk + ", -15%);" +
                "-fx-border-radius: 17;" +
                "-fx-border-width: 1;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, #00000018, 9, 0.12, 0, 3);"
        );

        StackPane resimAlani = new StackPane();

        resimAlani.setPrefSize(145, 105);
        resimAlani.setMinSize(145, 105);
        resimAlani.setMaxSize(145, 105);

        String yol = tarif.getGorselYolu();

        if (yol == null || yol.isBlank()) {
            yol = tarifResmiBul(tarif.getAd());
        }

        if (yol == null || yol.isBlank()) {
            yol = kategoriResmiBul(tarif.getKategori());
        }

        boolean resimYuklendi = false;

        if (yol != null && !yol.isBlank()) {

            try {

                Image resim;

                if (yol.startsWith("http") || yol.startsWith("file:")) {
                    resim = new Image(yol);
                } else {

                    File resimDosyasi = new File(yol);

                    resim = resimDosyasi.exists()
                            ? new Image(resimDosyasi.toURI().toString())
                            : null;
                }

                if (resim != null && !resim.isError()) {

                    ImageView iv = new ImageView(resim);

                    iv.setFitWidth(145);
                    iv.setFitHeight(105);
                    iv.setPreserveRatio(true);
                    iv.setSmooth(true);

                    resimAlani.getChildren().add(iv);

                    resimYuklendi = true;
                }

            } catch (Exception ignored) {
                // Görsel yüklenemezse yer tutucu gösterilir.
            }
        }

        if (!resimYuklendi) {

            Label yerTutucu = new Label("Görsel Yok");

            yerTutucu.setStyle(
                    "-fx-text-fill: #95877A;" +
                    "-fx-font-size: 12px;"
            );

            resimAlani.getChildren().add(yerTutucu);
        }

        Label adEtiketi = new Label(tarif.getAd());

        adEtiketi.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #40563A;" +
                "-fx-font-size: 14px;"
        );

        adEtiketi.setWrapText(true);
        adEtiketi.setAlignment(Pos.CENTER);

        Label idEtiketi = new Label("TARİF #" + tarif.getId());

        idEtiketi.setStyle(
                "-fx-background-color: #E7EDE0;" +
                "-fx-text-fill: #647A50;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 5 10 5 10;" +
                "-fx-background-radius: 20;"
        );

        Label sureEtiketi =
                new Label("◷  " + tarif.getSureDk() + " dakika");

        sureEtiketi.setStyle(
                "-fx-text-fill: #8B7868;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        Button favoriButonu = new Button(
                favoriler.contains(tarif.getId()) ? "♥" : "♡"
        );

        favoriButonu.setStyle(
                "-fx-background-color: #FFF9F4;" +
                "-fx-text-fill: #D46F79;" +
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;" +
                "-fx-cursor: hand;" +
                "-fx-padding: 3 10 3 10;"
        );

        favoriButonu.setTooltip(
                new Tooltip("Favorilere ekle veya çıkar")
        );

        favoriButonu.setOnAction(e -> {

            int id = tarif.getId();

            if (favoriler.contains(id)) {

                favoriler.remove(id);
                mesaj("Tarif favorilerden çıkarıldı.");

            } else {

                favoriler.add(id);
                mesaj("Tarif favorilere eklendi. ♥");
            }

            favorileriKaydet();

            kataloguYenile(aramaAlani.getText());
        });

        HBox favoriSatiri = new HBox(favoriButonu);
        favoriSatiri.setAlignment(Pos.CENTER_RIGHT);

        kart.getChildren().addAll(
                favoriSatiri,
                resimAlani,
                idEtiketi,
                adEtiketi,
                sureEtiketi
        );

        kart.setOnMouseClicked(
                e -> seciliSatiriYukle(tarif.getAd())
        );

        return kart;
    }

    // =====================================================
    // FAVORİLERİ DOSYAYA KAYDETME
    // =====================================================

    private void favorileriKaydet() {

        try {

            ArrayList<String> satirlar = new ArrayList<>();

            for (Integer id : favoriler) {
                satirlar.add(String.valueOf(id));
            }

            Files.write(
                    Paths.get("favoriler.txt"),
                    satirlar,
                    StandardCharsets.UTF_8
            );

        } catch (IOException e) {

            uyar("Favoriler kaydedilemedi: " + e.getMessage());
        }
    }

    // =====================================================
    // FAVORİLERİ DOSYADAN YÜKLEME
    // =====================================================

    private void favorileriYukle() {

        try {

            if (!Files.exists(Paths.get("favoriler.txt"))) {
                return;
            }

            for (String satir : Files.readAllLines(
                    Paths.get("favoriler.txt"),
                    StandardCharsets.UTF_8)) {

                try {

                    int id = Integer.parseInt(satir.trim());

                    if (id > 0) {
                        favoriler.add(id);
                    }

                } catch (NumberFormatException ignored) {
                    // Hatalı ID satırı atlanır.
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Favoriler yüklenemedi: " + e.getMessage()
            );
        }
    }

    // =====================================================
    // MESAJ VE UYARI
    // =====================================================

    private void mesaj(String metin) {

        new Alert(
                Alert.AlertType.INFORMATION,
                metin
        ).showAndWait();
    }

    private void uyar(String metin) {

        new Alert(
                Alert.AlertType.WARNING,
                metin
        ).showAndWait();
    }
}

