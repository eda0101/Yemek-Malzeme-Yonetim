
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TarifEkrani {

    private TarifListesi tarifListesi;
    private MalzemeListesi malzemeListesi;
    private DosyaYonetimi dosya;

    private TextField idAlani = new TextField();
    private TextField adAlani = new TextField();
    private TextField kategoriAlani = new TextField();
    private TextField sureAlani = new TextField();
    private TextField malzemeAlani = new TextField();
    private TextField aramaAlani = new TextField();

    private ListView<String> liste = new ListView<>();

    private ObservableList<String> gorunenTarifler =
            FXCollections.observableArrayList();

    private final String arkaPlan = "#F7F3E9";
    private final String yesil = "#647A50";
    private final String koyuYesil = "#40563A";
    private final String kiremit = "#B9785C";

    public TarifEkrani(TarifListesi tarifListesi,
                       MalzemeListesi malzemeListesi,
                       DosyaYonetimi dosya) {

        this.tarifListesi = tarifListesi;
        this.malzemeListesi = malzemeListesi;
        this.dosya = dosya;
    }

    public void goster() {

        Stage pencere = new Stage();
        pencere.setTitle("Tarif İşlemleri");

        idAlani.setPromptText("Tarif ID");
        adAlani.setPromptText("Tarif adı");
        kategoriAlani.setPromptText("Kategori");
        sureAlani.setPromptText("Hazırlama süresi (dakika)");
        malzemeAlani.setPromptText("Malzemeler (virgülle ayırın)");
        aramaAlani.setPromptText("ID veya tarif adına göre ara");

        TextField[] girisAlanlari = {
            idAlani,
            adAlani,
            kategoriAlani,
            sureAlani,
            malzemeAlani,
            aramaAlani
        };

        for (TextField alan : girisAlanlari) {
            alan.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #DED8C9;" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;" +
                "-fx-padding: 11;" +
                "-fx-font-size: 13px;"
            );
        }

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
        tumunuGosterButonu.setOnAction(e -> yenile());
        temizleButonu.setOnAction(e -> temizle());

        liste.setItems(gorunenTarifler);

        liste.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #DED8C9;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-control-inner-background: white;" +
            "-fx-font-size: 13px;"
        );

        liste.setOnMouseClicked(e -> {

            String secilen = liste.getSelectionModel()
                    .getSelectedItem();

            if (secilen != null) {

                String[] bilgiler = secilen.split(";", 5);

                if (bilgiler.length == 5) {
                    idAlani.setText(bilgiler[0]);
                    adAlani.setText(bilgiler[1]);
                    kategoriAlani.setText(bilgiler[2]);
                    sureAlani.setText(bilgiler[3]);
                    malzemeAlani.setText(bilgiler[4]);
                }
            }
        });

        Label baslik = new Label("TARİF YÖNETİMİ");

        baslik.setStyle(
            "-fx-font-family: Georgia;" +
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + koyuYesil + ";"
        );

        Label aciklama = new Label(
            "Tariflerini oluştur, düzenle ve kolayca yönet."
        );

        aciklama.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #827765;"
        );

        Label bilgiBasligi = baslikStili("Tarif Bilgileri");
        Label aramaBasligi = baslikStili("Tarif Sorgulama");
        Label listeBasligi = baslikStili("Kayıtlı Tarifler");

        VBox alanlarKutusu = new VBox(
            10,
            idAlani,
            adAlani,
            kategoriAlani,
            sureAlani,
            malzemeAlani
        );

        HBox butonlar = new HBox(
            10,
            ekleButonu,
            guncelleButonu,
            silButonu,
            temizleButonu
        );

        butonlar.setAlignment(Pos.CENTER_LEFT);

        HBox aramaSatiri = new HBox(
            10,
            aramaAlani,
            araButonu,
            tumunuGosterButonu
        );

        aramaSatiri.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(aramaAlani, Priority.ALWAYS);

        VBox bilgiKarti = new VBox(
            13,
            bilgiBasligi,
            alanlarKutusu,
            butonlar
        );

        bilgiKarti.setPadding(new Insets(18));
        bilgiKarti.setStyle(kartStili());

        VBox aramaKarti = new VBox(
            12,
            aramaBasligi,
            aramaSatiri
        );

        aramaKarti.setPadding(new Insets(18));
        aramaKarti.setStyle(kartStili());

        VBox listeKarti = new VBox(
            12,
            listeBasligi,
            liste
        );

        listeKarti.setPadding(new Insets(18));
        listeKarti.setStyle(kartStili());
        VBox.setVgrow(liste, Priority.ALWAYS);

        VBox duzen = new VBox(
            16,
            baslik,
            aciklama,
            bilgiKarti,
            aramaKarti,
            listeKarti
        );

        duzen.setPadding(new Insets(25));
        duzen.setStyle(
            "-fx-background-color: " + arkaPlan + ";"
        );

        ScrollPane kaydirma = new ScrollPane(duzen);

        kaydirma.setFitToWidth(true);

        kaydirma.setStyle(
            "-fx-background: " + arkaPlan + ";" +
            "-fx-background-color: " + arkaPlan + ";"
        );

        yenile();

        Scene scene = new Scene(kaydirma, 900, 760);

        pencere.setScene(scene);
        pencere.show();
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

            if (tarifListesi.ara(id) != null) {
                uyar("Bu ID zaten kullanılıyor.");
                return;
            }

            String tarifAdi = adAlani.getText().trim();
            String kategori = kategoriAlani.getText().trim();
            String malzemeMetni = malzemeAlani.getText().trim();

            if (tarifAdi.isEmpty()
                    || kategori.isEmpty()
                    || malzemeMetni.isEmpty()
                    || sure <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Tarif tarif = new Tarif(
                id,
                tarifAdi,
                kategori,
                sure,
                malzemeMetni
            );

            tarifListesi.ekle(tarif);

            malzemeleriKontrolEt(malzemeMetni);

            kaydet();
            yenile();
            temizle();

            mesaj("Tarif ve malzemeleri başarıyla eklendi.");

        } catch (NumberFormatException e) {
            uyar("ID ve süre sayısal olmalıdır.");
        }
    }

    private void guncelle() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());
            int sure = Integer.parseInt(sureAlani.getText().trim());

            if (tarifListesi.ara(id) == null) {
                uyar("Bu ID ile tarif bulunamadı.");
                return;
            }

            String tarifAdi = adAlani.getText().trim();
            String kategori = kategoriAlani.getText().trim();
            String malzemeMetni = malzemeAlani.getText().trim();

            if (tarifAdi.isEmpty()
                    || kategori.isEmpty()
                    || malzemeMetni.isEmpty()
                    || sure <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Tarif yeni = new Tarif(
                id,
                tarifAdi,
                kategori,
                sure,
                malzemeMetni
            );

            tarifListesi.guncelle(yeni);

            malzemeleriKontrolEt(malzemeMetni);

            kaydet();
            yenile();
            temizle();

            mesaj("Tarif ve malzemeleri başarıyla güncellendi.");

        } catch (NumberFormatException e) {
            uyar("ID ve süre sayısal olmalıdır.");
        }
    }

    private void sil() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());

            if (tarifListesi.sil(id)) {

                kaydet();
                yenile();
                temizle();

                mesaj("Tarif başarıyla silindi.");

            } else {
                uyar("Bu ID ile tarif bulunamadı.");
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

        gorunenTarifler.clear();

        try {

            int id = Integer.parseInt(aranan);

            Tarif bulunan = tarifListesi.ara(id);

            if (bulunan != null) {
                gorunenTarifler.add(bulunan.satirYap());
            }

        } catch (NumberFormatException e) {

            for (String satir : tarifListesi.satirlariGetir()) {

                String[] bilgiler = satir.split(";", 6);

                if (bilgiler.length == 6
                        && bilgiler[2].toLowerCase()
                        .contains(aranan.toLowerCase())) {

                    gorunenTarifler.add(satir.substring(2));
                }
            }
        }

        if (gorunenTarifler.isEmpty()) {
            uyar("Aranan tarif bulunamadı.");
        }
    }

    private void yenile() {

        tarifListesi.sirala();

        gorunenTarifler.clear();

        for (String satir : tarifListesi.satirlariGetir()) {
            gorunenTarifler.add(satir.substring(2));
        }
    }

    private void kaydet() {

        java.util.ArrayList<String> veriler =
                new java.util.ArrayList<>();

        veriler.addAll(tarifListesi.satirlariGetir());
        veriler.addAll(malzemeListesi.satirlariGetir());

        dosya.dosyayaYaz(veriler);
    }

    private void temizle() {

        idAlani.clear();
        adAlani.clear();
        kategoriAlani.clear();
        sureAlani.clear();
        malzemeAlani.clear();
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

