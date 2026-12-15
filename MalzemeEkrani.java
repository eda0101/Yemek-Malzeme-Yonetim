
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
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

        idAlani.setPromptText("Malzeme ID");
        adAlani.setPromptText("Malzeme adı");
        miktarAlani.setPromptText("Miktar");
        birimAlani.setPromptText("Birim (Kg, Adet, Litre...)");
        aramaAlani.setPromptText("ID veya malzeme adına göre ara");

        Button ekleButonu = new Button("Malzeme Ekle");
        Button guncelleButonu = new Button("Güncelle");
        Button silButonu = new Button("Sil");
        Button araButonu = new Button("Ara");
        Button tumunuGosterButonu = new Button("Tümünü Göster");
        Button temizleButonu = new Button("Alanları Temizle");

        ekleButonu.setOnAction(e -> ekle());
        guncelleButonu.setOnAction(e -> guncelle());
        silButonu.setOnAction(e -> sil());
        araButonu.setOnAction(e -> ara());
        tumunuGosterButonu.setOnAction(e -> yenile());
        temizleButonu.setOnAction(e -> temizle());

        liste.setItems(gorunenMalzemeler);

        liste.setOnMouseClicked(e -> {

            String secilen = liste.getSelectionModel()
                    .getSelectedItem();

            if (secilen != null) {

                String[] bilgiler = secilen.split(";", 4);

                idAlani.setText(bilgiler[0]);
                adAlani.setText(bilgiler[1]);
                miktarAlani.setText(bilgiler[2]);
                birimAlani.setText(bilgiler[3]);
            }
        });

        VBox alanlar = new VBox(10,
                idAlani,
                adAlani,
                miktarAlani,
                birimAlani
        );

        HBox butonlar = new HBox(10,
                ekleButonu,
                guncelleButonu,
                silButonu,
                temizleButonu
        );

        HBox aramaSatiri = new HBox(10,
                aramaAlani,
                araButonu,
                tumunuGosterButonu
        );

        VBox duzen = new VBox(15,
                new Label("MALZEME YÖNETİMİ"),
                alanlar,
                butonlar,
                new Label("Malzeme Sorgulama"),
                aramaSatiri,
                new Label("Kayıtlı Malzemeler"),
                liste
        );

        duzen.setPadding(new Insets(20));

        yenile();

        pencere.setScene(new Scene(duzen, 850, 600));
        pencere.show();
    }

    private void ekle() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());
            double miktar = Double.parseDouble(
                    miktarAlani.getText().trim().replace(",", ".")
            );

            if (malzemeListesi.ara(id) != null) {
                uyar("Bu ID zaten kullanılıyor.");
                return;
            }

            if (adAlani.getText().trim().isEmpty()
                    || birimAlani.getText().trim().isEmpty()
                    || miktar <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Malzeme malzeme = new Malzeme(
                    id,
                    adAlani.getText().trim(),
                    miktar,
                    birimAlani.getText().trim()
            );

            malzemeListesi.ekle(malzeme);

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

            if (malzemeListesi.ara(id) == null) {
                uyar("Bu ID ile malzeme bulunamadı.");
                return;
            }

            if (adAlani.getText().trim().isEmpty()
                    || birimAlani.getText().trim().isEmpty()
                    || miktar <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Malzeme yeni = new Malzeme(
                    id,
                    adAlani.getText().trim(),
                    miktar,
                    birimAlani.getText().trim()
            );

            malzemeListesi.guncelle(yeni);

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

                if (bilgiler.length == 5
                        && bilgiler[2].toLowerCase()
                        .contains(aranan.toLowerCase())) {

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

        java.util.ArrayList<String> veriler =
                new java.util.ArrayList<>();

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

