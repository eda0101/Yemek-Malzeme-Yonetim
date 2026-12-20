
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MalzemeEkrani {

    private TarifListesi tarifListesi;
    private MalzemeListesi malzemeListesi;
    private DosyaYonetimi dosya;

    private TextField idAlani = new TextField();
    private TextField adAlani = new TextField();
    private TextField miktarAlani = new TextField();
    private TextField birimAlani = new TextField();
    private TextField aramaAlani = new TextField();

    private ListView<String> liste = new ListView<>();

    private ObservableList<String> gorunenMalzemeler =
            FXCollections.observableArrayList();

    private final String arkaPlan = "#F7F3E9";
    private final String yesil = "#647A50";
    private final String koyuYesil = "#40563A";
    private final String kiremit = "#B9785C";
    private final String metinRengi = "#5B554A";
    private final String kartRengi = "#FFFEFA";

    public MalzemeEkrani(TarifListesi tarifListesi,
                         MalzemeListesi malzemeListesi,
                         DosyaYonetimi dosya) {
        this.tarifListesi = tarifListesi;
        this.malzemeListesi = malzemeListesi;
        this.dosya = dosya;
    }

    public void goster() {

        Stage pencere = new Stage();
        pencere.setTitle("Malzeme İşlemleri");

        Button geriButonu = new Button("← Ana Menüye Dön");
        geriButonu.setStyle(
            "-fx-background-color: " + koyuYesil + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 17;" +
            "-fx-cursor: hand;"
        );
        geriButonu.setOnAction(e -> pencere.close());

        Label ustMotif = new Label("✿    ❋    ❧    ✦    ❀    ❋    ✿");
        ustMotif.setFont(Font.font("Georgia", 19));
        ustMotif.setTextFill(Color.web("#F7F3E9"));

        Region bosluk = new Region();
        HBox.setHgrow(bosluk, Priority.ALWAYS);

        HBox ustSatir = new HBox(geriButonu, bosluk, ustMotif);
        ustSatir.setAlignment(Pos.CENTER_LEFT);
        ustSatir.setPadding(new Insets(13, 17, 13, 17));
        ustSatir.setStyle(
            "-fx-background-color: linear-gradient(to right, #647A50, #87956B);" +
            "-fx-background-radius: 13;"
        );

        Label baslik = new Label("MALZEME BAHÇESİ");
        baslik.setFont(Font.font("Georgia", 27));
        baslik.setTextFill(Color.web(koyuYesil));

        Label aciklama = new Label(
            "Mutfağındaki malzemeleri düzenle, miktarlarını takip et."
        );
        aciklama.setStyle(
            "-fx-text-fill: " + metinRengi + ";" +
            "-fx-font-size: 13px;"
        );

        Label dekor = new Label("❧  MUTFAĞININ KÜÇÜK ENVANTERİ  ❧");
        dekor.setFont(Font.font("Georgia", 11));
        dekor.setTextFill(Color.web("#A68A68"));

        VBox baslikKutusu = new VBox(7, baslik, aciklama, dekor);
        baslikKutusu.setPadding(new Insets(8, 5, 5, 5));

        idAlani.setPromptText("Malzeme ID");
        adAlani.setPromptText("Malzeme adı");
        miktarAlani.setPromptText("Miktar");
        birimAlani.setPromptText("Birim (Kg, Adet, Litre...)");
        aramaAlani.setPromptText("ID veya malzeme adına göre ara");

        TextField[] girisAlanlari = {
            idAlani, adAlani, miktarAlani, birimAlani, aramaAlani
        };

        for (TextField alan : girisAlanlari) {
            alan.setStyle(
                "-fx-background-color: #FFFFFF;" +
                "-fx-border-color: #DDD5C5;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 12;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: " + metinRengi + ";"
            );
        }

        Button ekleButonu = new Button("＋ Malzeme Ekle");
        Button guncelleButonu = new Button("✎ Güncelle");
        Button silButonu = new Button("✕ Sil");
        Button temizleButonu = new Button("Temizle");

        Button[] butonlar = {
            ekleButonu, guncelleButonu, silButonu, temizleButonu
        };

        for (Button buton : butonlar) {
            buton.setStyle(
                "-fx-background-color: " + yesil + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 11 15;" +
                "-fx-cursor: hand;"
            );
        }

        silButonu.setStyle(
            "-fx-background-color: " + kiremit + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 11 15;" +
            "-fx-cursor: hand;"
        );

        temizleButonu.setStyle(
            "-fx-background-color: #E8E0D1;" +
            "-fx-text-fill: " + koyuYesil + ";" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 11 15;" +
            "-fx-cursor: hand;"
        );

        ekleButonu.setOnAction(e -> ekle());
        guncelleButonu.setOnAction(e -> guncelle());
        silButonu.setOnAction(e -> sil());
        temizleButonu.setOnAction(e -> temizle());

        Label bilgiBasligi = new Label("✿  MALZEME BİLGİLERİ");
        bilgiBasligi.setFont(Font.font("Georgia", 17));
        bilgiBasligi.setTextFill(Color.web(koyuYesil));

        Label bilgiAciklama = new Label(
            "Yeni malzeme eklemek veya kayıtlı bir malzemeyi düzenlemek için alanları doldur."
        );
        bilgiAciklama.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #827765;"
        );
        bilgiAciklama.setWrapText(true);

        VBox alanlarKutusu = new VBox(
            11, bilgiBasligi, bilgiAciklama,
            idAlani, adAlani, miktarAlani, birimAlani
        );

        HBox islemButonlari = new HBox(
            9, ekleButonu, guncelleButonu, silButonu, temizleButonu
        );
        islemButonlari.setAlignment(Pos.CENTER_LEFT);

        VBox bilgiKarti = new VBox(16, alanlarKutusu, islemButonlari);
        bilgiKarti.setPadding(new Insets(20));
        bilgiKarti.setStyle(
            "-fx-background-color: " + kartRengi + ";" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #E8E0D1;" +
            "-fx-border-radius: 16;"
        );

        Button araButonu = new Button("⌕ Ara");
        Button tumunuGosterButonu = new Button("Tümünü Göster");

        araButonu.setStyle(
            "-fx-background-color: " + yesil + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 12 19;" +
            "-fx-cursor: hand;"
        );

        tumunuGosterButonu.setStyle(
            "-fx-background-color: #E8E0D1;" +
            "-fx-text-fill: " + koyuYesil + ";" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 12 16;" +
            "-fx-cursor: hand;"
        );

        araButonu.setOnAction(e -> ara());
        tumunuGosterButonu.setOnAction(e -> {
            aramaAlani.clear();
            yenile();
        });

        Label aramaBasligi = new Label("⌕  MALZEME SORGULAMA");
        aramaBasligi.setFont(Font.font("Georgia", 17));
        aramaBasligi.setTextFill(Color.web(koyuYesil));

        HBox aramaSatiri = new HBox(
            10, aramaAlani, araButonu, tumunuGosterButonu
        );
        aramaSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(aramaAlani, Priority.ALWAYS);

        VBox aramaKarti = new VBox(13, aramaBasligi, aramaSatiri);
        aramaKarti.setPadding(new Insets(20));
        aramaKarti.setStyle(
            "-fx-background-color: " + kartRengi + ";" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #E8E0D1;" +
            "-fx-border-radius: 16;"
        );

        Label listeBasligi = new Label("❀  KAYITLI MALZEMELER");
        listeBasligi.setFont(Font.font("Georgia", 17));
        listeBasligi.setTextFill(Color.web(koyuYesil));

        Label listeAciklama = new Label(
            "Bir malzemeye tıklayarak bilgilerini düzenleme alanına aktarabilirsin."
        );
        listeAciklama.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #827765;"
        );

        liste.setItems(gorunenMalzemeler);
        liste.setPrefHeight(270);
        liste.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #DDD5C5;" +
            "-fx-border-radius: 11;" +
            "-fx-background-radius: 11;" +
            "-fx-control-inner-background: white;" +
            "-fx-font-size: 13px;"
        );

        liste.setOnMouseClicked(e -> {
            String secilen = liste.getSelectionModel().getSelectedItem();

            if (secilen != null) {
                String[] bilgiler = secilen.split(";", 4);

                if (bilgiler.length == 4) {
                    idAlani.setText(bilgiler[0]);
                    adAlani.setText(bilgiler[1]);
                    miktarAlani.setText(bilgiler[2]);
                    birimAlani.setText(bilgiler[3]);
                }
            }
        });

        VBox listeKarti = new VBox(
            12, listeBasligi, listeAciklama, liste
        );
        listeKarti.setPadding(new Insets(20));
        listeKarti.setStyle(
            "-fx-background-color: " + kartRengi + ";" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #E8E0D1;" +
            "-fx-border-radius: 16;"
        );

        Label altYazi = new Label(
            "✿  Mutfağında bereket, sofranda lezzet eksik olmasın.  ✿"
        );
        altYazi.setFont(Font.font("Georgia", 12));
        altYazi.setTextFill(Color.web("#827765"));
        altYazi.setAlignment(Pos.CENTER);

        VBox duzen = new VBox(
            17, ustSatir, baslikKutusu,
            bilgiKarti, aramaKarti, listeKarti, altYazi
        );

        duzen.setPadding(new Insets(22));
        duzen.setStyle("-fx-background-color: " + arkaPlan + ";");

        yenile();

        ScrollPane kaydirma = new ScrollPane(duzen);
        kaydirma.setFitToWidth(true);
        kaydirma.setStyle(
            "-fx-background: " + arkaPlan + ";" +
            "-fx-background-color: " + arkaPlan + ";"
        );

        pencere.setScene(new Scene(kaydirma, 950, 800));
        pencere.show();
    }

    private void ekle() {
        try {
            int id = Integer.parseInt(idAlani.getText().trim());
            double miktar = Double.parseDouble(
                miktarAlani.getText().trim().replace(",", ".")
            );

            String ad = adAlani.getText().trim();
            String birim = birimAlani.getText().trim();

            if (malzemeListesi.ara(id) != null) {
                uyar("Bu ID zaten kullanılıyor.");
                return;
            }

            if (ad.isEmpty() || birim.isEmpty() || miktar <= 0) {
                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            malzemeListesi.ekle(new Malzeme(id, ad, miktar, birim));
            kaydet();
            yenile();
            temizle();
            mesaj("Malzeme başarıyla eklendi.");

        } catch (NumberFormatException e) {
            uyar("ID tam sayı, miktar sayısal olmalıdır.");
        }
    }

    private void guncelle() {
        try {
            int id = Integer.parseInt(idAlani.getText().trim());
            double miktar = Double.parseDouble(
                miktarAlani.getText().trim().replace(",", ".")
            );

            String ad = adAlani.getText().trim();
            String birim = birimAlani.getText().trim();

            if (malzemeListesi.ara(id) == null) {
                uyar("Bu ID ile malzeme bulunamadı.");
                return;
            }

            if (ad.isEmpty() || birim.isEmpty() || miktar <= 0) {
                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            malzemeListesi.guncelle(
                new Malzeme(id, ad, miktar, birim)
            );

            kaydet();
            yenile();
            temizle();
            mesaj("Malzeme başarıyla güncellendi.");

        } catch (NumberFormatException e) {
            uyar("ID tam sayı, miktar sayısal olmalıdır.");
        }
    }

    private void sil() {
        try {
            int id = Integer.parseInt(idAlani.getText().trim());

            if (malzemeListesi.sil(id)) {
                kaydet();
                yenile();
                temizle();
                mesaj("Malzeme başarıyla silindi.");
            } else {
                uyar("Bu ID ile malzeme bulunamadı.");
            }

        } catch (NumberFormatException e) {
            uyar("Silmek için geçerli bir ID girin.");
        }
    }

    private void ara() {
        String aranan = aramaAlani.getText().trim();

        if (aranan.isEmpty()) {
            uyar("Lütfen arama bilgisi girin.");
            return;
        }

        gorunenMalzemeler.clear();

        try {
            int id = Integer.parseInt(aranan);
            Malzeme bulunan = malzemeListesi.ara(id);

            if (bulunan != null) {
                gorunenMalzemeler.add(bulunan.satirYap());
            }

        } catch (NumberFormatException e) {
            for (String satir : malzemeListesi.satirlariGetir()) {
                String[] bilgiler = satir.split(";", 5);

                if (bilgiler.length == 5 &&
                    bilgiler[2].toLowerCase().contains(aranan.toLowerCase())) {
                    gorunenMalzemeler.add(satir.substring(2));
                }
            }
        }

        if (gorunenMalzemeler.isEmpty()) {
            uyar("Aranan malzeme bulunamadı.");
        }
    }

    private void yenile() {
        malzemeListesi.sirala();
        gorunenMalzemeler.clear();

        for (String satir : malzemeListesi.satirlariGetir()) {
            gorunenMalzemeler.add(satir.substring(2));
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
        miktarAlani.clear();
        birimAlani.clear();
        aramaAlani.clear();
        liste.getSelectionModel().clearSelection();
    }

    private void mesaj(String metin) {
        new Alert(Alert.AlertType.INFORMATION, metin).showAndWait();
    }

    private void uyar(String metin) {
        new Alert(Alert.AlertType.WARNING, metin).showAndWait();
    }
}
