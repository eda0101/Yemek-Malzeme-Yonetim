
import java.io.File;
import java.util.ArrayList;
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

    private TextField idAlani = new TextField();
    private TextField adAlani = new TextField();
    private TextField kategoriAlani = new TextField();
    private TextField sureAlani = new TextField();

    private ComboBox<String> kategoriFiltre = new ComboBox<>();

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

    private ListView<String> tarifMalzemeListesi =
            new ListView<>();

    private ObservableList<String> gorunenMalzemeler =
            FXCollections.observableArrayList();

    private ArrayList<TarifMalzemesi> tarifMalzemeleri =
            new ArrayList<>();

    private VBox katalogAlani = new VBox(18);

    private final String arkaPlan = "#F7F3E9";
    private final String yesil = "#647A50";
    private final String koyuYesil = "#40563A";
    private final String kiremit = "#B9785C";

    public TarifEkrani(
            TarifListesi tarifListesi,
            MalzemeListesi malzemeListesi,
            DosyaYonetimi dosya) {

        this.tarifListesi = tarifListesi;
        this.malzemeListesi = malzemeListesi;
        this.dosya = dosya;
    }

    public void goster() {

        Stage pencere = new Stage();
        pencere.setTitle("Tarif İşlemleri");

        Button geriButonu = new Button("← Ana Menüye Dön");
        butonStili(geriButonu, "#A66B43");
        geriButonu.setOnAction(e -> pencere.close());

        HBox ustSatir = new HBox(geriButonu);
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

        aramaAlani.setPromptText("ID veya tarif adına göre ara");

        String alanStili =
                "-fx-background-color: white;" +
                "-fx-border-color: #DED8C9;" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;" +
                "-fx-padding: 11;" +
                "-fx-font-size: 13px;";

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

        yapilisAlani.setPrefRowCount(4);
        yapilisAlani.setWrapText(true);
        yapilisAlani.setStyle(alanStili);

        Button resimSecButonu = new Button("Resim Seç");
        butonStili(resimSecButonu, "#84966B");
        resimSecButonu.setOnAction(e -> resimDosyasiSec(pencere));

        Button malzemeEkleButonu = new Button("Malzeme Ekle");
        Button malzemeSilButonu = new Button("Seçili Malzemeyi Sil");
        Button hesaplaButonu = new Button("Miktarları Hesapla");

        butonStili(malzemeEkleButonu, yesil);
        butonStili(malzemeSilButonu, kiremit);
        butonStili(hesaplaButonu, "#84966B");

        malzemeEkleButonu.setOnAction(e -> tarifMalzemesiEkle());
        malzemeSilButonu.setOnAction(e -> tarifMalzemesiSil());
        hesaplaButonu.setOnAction(e -> miktarlariHesapla());

        Button ekleButonu = new Button("Tarif Ekle");
        Button guncelleButonu = new Button("Güncelle");
        Button silButonu = new Button("Sil");
        Button araButonu = new Button("Ara");
        Button tumunuGosterButonu = new Button("Tümünü Göster");
        Button temizleButonu = new Button("Alanları Temizle");

        butonStili(ekleButonu, yesil);
        butonStili(guncelleButonu, "#84966B");
        butonStili(silButonu, kiremit);
        butonStili(araButonu, yesil);
        butonStili(tumunuGosterButonu, koyuYesil);
        butonStili(temizleButonu, "#A69A83");

        ekleButonu.setOnAction(e -> ekle());
        guncelleButonu.setOnAction(e -> guncelle());
        silButonu.setOnAction(e -> sil());
        araButonu.setOnAction(e -> ara());

        tumunuGosterButonu.setOnAction(e -> {
            aramaAlani.clear();
            kategoriFiltre.setValue("Tüm Kategoriler");
            yenile();
        });

        temizleButonu.setOnAction(e -> temizle());

        resimGosterge.setFitWidth(360);
        resimGosterge.setFitHeight(210);
        resimGosterge.setPreserveRatio(true);

        resimDurumEtiketi.setStyle(
                "-fx-text-fill: #827765; -fx-font-size: 12px;"
        );

        seciliTarifDetayAlani.setEditable(false);
        seciliTarifDetayAlani.setWrapText(true);
        seciliTarifDetayAlani.setPrefRowCount(8);
        seciliTarifDetayAlani.setStyle(alanStili);

        tarifMalzemeListesi.setItems(gorunenMalzemeler);
        tarifMalzemeListesi.setPrefHeight(130);
        tarifMalzemeListesi.setStyle(alanStili);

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
                "-fx-text-fill: #827765;"
        );

        Label bilgiBasligi = baslikStili("Tarif Bilgileri");
        Label malzemeBasligi = baslikStili("Tarif Malzemeleri");
        Label onizlemeBasligi = baslikStili("Seçili Tarif: Görsel ve Yapılışı");
        Label aramaBasligi = baslikStili("Tarif Sorgulama");
        Label listeBasligi = baslikStili("Yemek Kategorileri");

        HBox gorselSatiri = new HBox(
                10, gorselYoluAlani, resimSecButonu
        );

        gorselSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(gorselYoluAlani, Priority.ALWAYS);

        VBox alanlarKutusu = new VBox(
                10,
                idAlani, adAlani, kategoriAlani,
                sureAlani, gorselSatiri, yapilisAlani
        );

        HBox malzemeGirisSatiri = new HBox(
                8,
                malzemeAdiAlani, miktarAlani,
                birimSecimi, malzemeEkleButonu
        );

        malzemeGirisSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(malzemeAdiAlani, Priority.ALWAYS);
        HBox.setHgrow(miktarAlani, Priority.ALWAYS);

        HBox kisiSatiri = new HBox(
                10, kisiSayisiAlani, hedefKisiAlani, hesaplaButonu
        );

        kisiSatiri.setAlignment(Pos.CENTER_LEFT);

        VBox malzemeKutusu = new VBox(
                10,
                malzemeBasligi, malzemeGirisSatiri,
                tarifMalzemeListesi, malzemeSilButonu, kisiSatiri
        );

        VBox alanlarKarti = new VBox(
                13, bilgiBasligi, alanlarKutusu, malzemeKutusu
        );

        HBox butonlar = new HBox(
                10, ekleButonu, guncelleButonu,
                silButonu, temizleButonu
        );

        butonlar.setAlignment(Pos.CENTER_LEFT);

        VBox bilgiKarti = new VBox(13, alanlarKarti, butonlar);
        bilgiKarti.setPadding(new Insets(18));
        bilgiKarti.setStyle(kartStili());

        VBox resimKutusu = new VBox(
                6, resimGosterge, resimDurumEtiketi
        );

        resimKutusu.setAlignment(Pos.CENTER);

        VBox onizlemeKarti = new VBox(
                12, onizlemeBasligi, resimKutusu,
                seciliTarifDetayAlani
        );

        onizlemeKarti.setPadding(new Insets(18));
        onizlemeKarti.setStyle(kartStili());

        HBox aramaSatiri = new HBox(
                10, kategoriFiltre, aramaAlani,
                araButonu, tumunuGosterButonu
        );

        aramaSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(kategoriFiltre, Priority.ALWAYS);
        HBox.setHgrow(aramaAlani, Priority.ALWAYS);

        VBox aramaKarti = new VBox(12, aramaBasligi, aramaSatiri);
        aramaKarti.setPadding(new Insets(18));
        aramaKarti.setStyle(kartStili());

        VBox listeKarti = new VBox(12, listeBasligi, katalogAlani);
        listeKarti.setPadding(new Insets(18));
        listeKarti.setStyle(kartStili());

        VBox duzen = new VBox(
                16,
                ustSatir, baslik, aciklama,
                bilgiKarti, onizlemeKarti,
                aramaKarti, listeKarti
        );

        duzen.setPadding(new Insets(25));
        duzen.setStyle("-fx-background-color: " + arkaPlan + ";");

        ScrollPane kaydirma = new ScrollPane(duzen);
        kaydirma.setFitToWidth(true);
        kaydirma.setStyle(
                "-fx-background: " + arkaPlan + ";" +
                "-fx-background-color: " + arkaPlan + ";"
        );

        yenile();

        Scene scene = new Scene(kaydirma, 920, 900);
        pencere.setScene(scene);
        pencere.show();
    }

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

            tarifMalzemeleri.add(new TarifMalzemesi(ad, miktar, birim));
            malzemeListesiniYenile();

            malzemeAdiAlani.clear();
            miktarAlani.clear();
            birimSecimi.setValue("Adet");

        } catch (NumberFormatException e) {
            uyar("Miktar sayısal bir değer olmalıdır.");
        }
    }

    private void tarifMalzemesiSil() {
        int secilen = tarifMalzemeListesi.getSelectionModel()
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
                    malzeme.getAd() + " - " +
                    malzeme.getMiktar() + " " +
                    malzeme.getBirim()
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
            int temelKisi = Integer.parseInt(kisiSayisiAlani.getText().trim());
            int hedefKisi = Integer.parseInt(hedefKisiAlani.getText().trim());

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

    private void seciliSatiriYukle(String secilen) {
        Tarif t = tarifListesi.adaGoreAra(secilen);

        if (t == null) {
            return;
        }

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

        String yapilis = t.getYapilis() == null ? "" : t.getYapilis();
        String yol = t.getGorselYolu() == null ? "" : t.getGorselYolu();

        yapilisAlani.setText(yapilis);
        gorselYoluAlani.setText(yol);

        if (yol == null || yol.isBlank()) {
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
                .append(" dk)\n");

        detay.append("Kişi sayısı: ")
                .append(t.getKisiSayisi())
                .append("\n\n");

        detay.append("Malzemeler:\n");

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
                .append(yapilis.isBlank()
                        ? "Yapılış bilgisi girilmemiş."
                        : yapilis);

        seciliTarifDetayAlani.setText(detay.toString());
    }

    private Label baslikStili(String metin) {
        Label label = new Label(metin);

        label.setStyle(
                "-fx-font-family: Georgia;" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + koyuYesil + ";"
        );

        return label;
    }

    private String kartStili() {
        return
                "-fx-background-color: #FFFDF8;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #E8E0D0;" +
                "-fx-border-radius: 15;";
    }

    private void butonStili(Button buton, String renk) {
        buton.setStyle(
                "-fx-background-color: " + renk + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 9;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-cursor: hand;"
        );
    }

    private void malzemeleriKontrolEt(String malzemeMetni) {
        if (malzemeMetni == null || malzemeMetni.isBlank()) {
            return;
        }

        String[] malzemeler = malzemeMetni.split(",");

        for (String malzemeAdi : malzemeler) {
            malzemeAdi = malzemeAdi.trim();

            if (!malzemeAdi.isEmpty()
                    && malzemeListesi.adaGoreAra(malzemeAdi) == null) {

                Malzeme yeniMalzeme = new Malzeme(
                        malzemeListesi.yeniIdBul(),
                        malzemeAdi,
                        1,
                        "Adet"
                );

                malzemeListesi.ekle(yeniMalzeme);
            }
        }
    }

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

            if (tarifAdi.isEmpty() || kategori.isEmpty()
                    || tarifMalzemeleri.isEmpty()
                    || sure <= 0 || kisi <= 0) {

                uyar("Tarif bilgilerini ve en az bir malzemeyi girin.");
                return;
            }

            Tarif tarif = new Tarif(
                    id, tarifAdi, kategori, sure,
                    malzemeMetni, yapilis, gorselYolu
            );

            tarif.setKisiSayisi(kisi);
            tarif.setTarifMalzemeleri(new ArrayList<>(tarifMalzemeleri));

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

            String malzemeMetni = tarifMalzemeleri.isEmpty()
                    ? mevcut.getMalzemeler()
                    : malzemeMetniOlustur();

            String gorselYolu = gorselYoluAlani.getText().trim();
            String yapilis = yapilisAlani.getText().trim();

            if (tarifAdi.isEmpty() || kategori.isEmpty()
                    || sure <= 0 || kisi <= 0) {

                uyar("Lütfen tarif bilgilerini doğru doldurun.");
                return;
            }

            Tarif yeni = new Tarif(
                    id, tarifAdi, kategori, sure,
                    malzemeMetni, yapilis, gorselYolu
            );

            yeni.setKisiSayisi(kisi);

            if (!tarifMalzemeleri.isEmpty()) {
                yeni.setTarifMalzemeleri(
                        new ArrayList<>(tarifMalzemeleri)
                );
            } else {
                yeni.setTarifMalzemeleri(
                        new ArrayList<>(mevcut.getTarifMalzemeleri())
                );
            }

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

    private void sil() {
        try {
            int id = Integer.parseInt(idAlani.getText().trim());

            if (tarifListesi.sil(id)) {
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

        String[] uzantilar = {".jpg", ".jpeg", ".png"};

        for (String uzanti : uzantilar) {
            File resimDosyasi = new File(
                    "resimler/" + dosyaAdi + uzanti
            );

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

        File resimDosyasi = new File(
                "resimler/" + dosyaAdi + ".jpg"
        );

        return resimDosyasi.exists()
                ? resimDosyasi.getPath()
                : null;
    }

    private void yenile() {
        tarifListesi.sirala();
        kataloguYenile("");
    }

    private int kataloguYenile(String aranan) {
        katalogAlani.getChildren().clear();

        String[] kategoriler = {
                "Kahvaltı", "Çorba", "Ana Yemek", "Tatlı", "Salata"
        };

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
            kartlar.setPrefWrapLength(750);

            int kategoriSayisi = 0;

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
                    String tarifKategori = bilgiler[3];
                    String ad = bilgiler[2];

                    if (!duzenleKategori(tarifKategori).equals(
                            duzenleKategori(kategori))) {
                        continue;
                    }

                    if (aranan != null && !aranan.isBlank()
                            && !ad.toLowerCase().contains(
                                    aranan.toLowerCase())
                            && !String.valueOf(id).equals(aranan)) {
                        continue;
                    }

                    Tarif tarif = tarifListesi.ara(id);

                    if (tarif == null) {
                        continue;
                    }

                    kartlar.getChildren().add(tarifKartiOlustur(tarif));
                    kategoriSayisi++;

                } catch (NumberFormatException ex) {
                    // Hatalı ID atlanır.
                }
            }

            if (kategoriSayisi > 0) {
                VBox kategoriBolumu = new VBox(
                        12, kategoriBasligi, kartlar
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
                    "Bu kategoride tarif bulunamadı."
            );

            bosMesaj.setStyle(
                    "-fx-font-size: 14px;" +
                    "-fx-text-fill: #827765;"
            );

            katalogAlani.getChildren().add(bosMesaj);
        }

        return toplam;
    }

    private VBox tarifKartiOlustur(Tarif tarif) {
        VBox kart = new VBox(8);

        kart.setAlignment(Pos.CENTER);
        kart.setPrefWidth(165);
        kart.setMinWidth(165);
        kart.setMaxWidth(165);
        kart.setPadding(new Insets(10));

        kart.setStyle(
                "-fx-background-color: #FFFDF8;" +
                "-fx-background-radius: 13;" +
                "-fx-border-color: #E8E0D0;" +
                "-fx-border-radius: 13;" +
                "-fx-cursor: hand;"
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
                    ImageView goruntu = new ImageView(resim);

                    goruntu.setFitWidth(145);
                    goruntu.setFitHeight(105);
                    goruntu.setPreserveRatio(false);
                    goruntu.setSmooth(true);

                    resimAlani.getChildren().add(goruntu);
                    resimYuklendi = true;
                }

            } catch (Exception ex) {
                System.out.println(
                        "Fotoğraf yüklenemedi: " + tarif.getAd()
                );
            }
        }

        if (!resimYuklendi) {
            Label emoji = new Label(
                    kategoriEmojisi(tarif.getKategori())
            );

            emoji.setStyle("-fx-font-size: 48px;");
            resimAlani.getChildren().add(emoji);

            resimAlani.setStyle(
                    "-fx-background-color: #F0EBDD;" +
                    "-fx-background-radius: 10;"
            );
        }

        Label yemekAdi = new Label(tarif.getAd());
        yemekAdi.setWrapText(true);
        yemekAdi.setMaxWidth(145);
        yemekAdi.setAlignment(Pos.CENTER);

        yemekAdi.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #40563A;"
        );

        Label sure = new Label(
                "⏱ " + tarif.getSureDk() + " dakika"
        );

        sure.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-text-fill: #827765;"
        );

        kart.getChildren().addAll(resimAlani, yemekAdi, sure);

        kart.setOnMouseClicked(e ->
                seciliSatiriYukle(tarif.getAd())
        );

        return kart;
    }

    private String kategoriEmojisi(String kategori) {
        String k = duzenleKategori(kategori);

        if (k.contains("kahvalti")) return "🍳";
        if (k.contains("corba")) return "🥣";
        if (k.contains("ana yemek")) return "🍲";
        if (k.contains("tatli")) return "🍰";
        if (k.contains("salata")) return "🥗";

        return "🍽️";
    }

    private void ara() {
        String aranan = aramaAlani.getText().trim();

        if (aranan.isEmpty()) {
            uyar("Lütfen tarif adı veya ID girin.");
            return;
        }

        int bulunan = kataloguYenile(aranan);

        if (bulunan == 0) {
            uyar("Aranan tarif bulunamadı.");
        }
    }

    private void kaydet() {
        ArrayList<String> veriler = new ArrayList<>();

        veriler.addAll(tarifListesi.satirlariGetir());
        veriler.addAll(malzemeListesi.satirlariGetir());

        dosya.dosyayaYaz(veriler);
    }

    private void temizle() {
        idAlani.clear();
        adAlani.clear();
        kategoriAlani.clear();
        sureAlani.clear();

        malzemeAdiAlani.clear();
        miktarAlani.clear();

        birimSecimi.setValue("Adet");

        tarifMalzemeleri.clear();
        gorunenMalzemeler.clear();

        kisiSayisiAlani.setText("2");
        hedefKisiAlani.setText("2");

        gorselYoluAlani.clear();
        yapilisAlani.clear();
        aramaAlani.clear();

        kategoriFiltre.setValue("Tüm Kategoriler");

        if (resimGosterge != null) {
            resimGosterge.setImage(null);
            resimDurumEtiketi.setText("Görsel seçilmedi");
        }

        seciliTarifDetayAlani.clear();
    }

    private void mesaj(String metin) {
        new Alert(Alert.AlertType.INFORMATION, metin).showAndWait();
    }

    private void uyar(String metin) {
        new Alert(Alert.AlertType.WARNING, metin).showAndWait();
    }
}

