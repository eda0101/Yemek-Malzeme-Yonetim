
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AnaEkran extends Application {

    private TarifListesi tarifListesi = new TarifListesi();
    private MalzemeListesi malzemeListesi = new MalzemeListesi();

    private DosyaYonetimi dosya =
            new DosyaYonetimi("veriler.yemek");

    @Override
    public void start(Stage stage) {

        // Program açılırken bütün verileri yükle.
        verileriYukle();

        Label baslik = new Label("YEMEK VE TARİF YÖNETİMİ");
        baslik.setFont(new Font("Arial", 24));

        Label aciklama = new Label(
                "Tariflerinizi ve malzemelerinizi kolayca yönetin."
        );

        Button tarifButonu = new Button("Tarif İşlemleri");
        Button malzemeButonu = new Button("Malzeme İşlemleri");
        Button cikisButonu = new Button("Çıkış");

        tarifButonu.setPrefWidth(220);
        malzemeButonu.setPrefWidth(220);
        cikisButonu.setPrefWidth(220);

        tarifButonu.setOnAction(e -> {
            new TarifEkrani(
                    tarifListesi,
                    malzemeListesi,
                    dosya
            ).goster();
        });

        malzemeButonu.setOnAction(e -> {
            new MalzemeEkrani(
                    tarifListesi,
                    malzemeListesi,
                    dosya
            ).goster();
        });

        cikisButonu.setOnAction(e -> stage.close());

        VBox anaDuzen = new VBox(20);

        anaDuzen.setAlignment(Pos.CENTER);
        anaDuzen.setPadding(new Insets(30));

        anaDuzen.getChildren().addAll(
                baslik,
                aciklama,
                tarifButonu,
                malzemeButonu,
                cikisButonu
        );

        Scene scene = new Scene(anaDuzen, 650, 450);

        stage.setTitle("Yemek ve Tarif Yönetim Sistemi");
        stage.setScene(scene);
        stage.show();
    }

    private void verileriYukle() {

        for (String satir : dosya.dosyadanOku()) {

            String[] bilgiler = satir.split(";", 6);

            try {

                if (bilgiler.length == 6
                        && bilgiler[0].equals("T")) {

                    Tarif tarif = new Tarif(
                            Integer.parseInt(bilgiler[1]),
                            bilgiler[2],
                            bilgiler[3],
                            Integer.parseInt(bilgiler[4]),
                            bilgiler[5]
                    );

                    tarifListesi.ekle(tarif);

                } else if (bilgiler.length == 5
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

