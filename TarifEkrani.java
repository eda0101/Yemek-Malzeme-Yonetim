
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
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

        Button ekleButonu = new Button("Tarif Ekle");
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

        liste.setItems(gorunenTarifler);

        liste.setOnMouseClicked(e -> {

            String secilen = liste.getSelectionModel()
                    .getSelectedItem();

            if (secilen != null) {

                String[] bilgiler = secilen.split(";", 5);

                idAlani.setText(bilgiler[0]);
                adAlani.setText(bilgiler[1]);
                kategoriAlani.setText(bilgiler[2]);
                sureAlani.setText(bilgiler[3]);
                malzemeAlani.setText(bilgiler[4]);
            }
        });

        VBox alanlar = new VBox(10,
                idAlani,
                adAlani,
                kategoriAlani,
                sureAlani,
                malzemeAlani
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
                new Label("TARİF YÖNETİMİ"),
                alanlar,
                butonlar,
                new Label("Tarif Sorgulama"),
                aramaSatiri,
                new Label("Kayıtlı Tarifler"),
                liste
        );

        duzen.setPadding(new Insets(20));

        yenile();

        pencere.setScene(new Scene(duzen, 850, 650));
        pencere.show();
    }

    private void ekle() {

        try {

            int id = Integer.parseInt(idAlani.getText().trim());
            int sure = Integer.parseInt(sureAlani.getText().trim());

            if (tarifListesi.ara(id) != null) {
                uyar("Bu ID zaten kullanılıyor.");
                return;
            }

            if (adAlani.getText().trim().isEmpty()
                    || kategoriAlani.getText().trim().isEmpty()
                    || malzemeAlani.getText().trim().isEmpty()
                    || sure <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Tarif tarif = new Tarif(
                    id,
                    adAlani.getText().trim(),
                    kategoriAlani.getText().trim(),
                    sure,
                    malzemeAlani.getText().trim()
            );

            tarifListesi.ekle(tarif);

            kaydet();
            yenile();
            temizle();

            mesaj("Tarif başarıyla eklendi.");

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

            if (adAlani.getText().trim().isEmpty()
                    || kategoriAlani.getText().trim().isEmpty()
                    || malzemeAlani.getText().trim().isEmpty()
                    || sure <= 0) {

                uyar("Lütfen tüm alanları doğru doldurun.");
                return;
            }

            Tarif yeni = new Tarif(
                    id,
                    adAlani.getText().trim(),
                    kategoriAlani.getText().trim(),
                    sure,
                    malzemeAlani.getText().trim()
            );

            tarifListesi.guncelle(yeni);

            kaydet();
            yenile();
            temizle();

            mesaj("Tarif başarıyla güncellendi.");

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

