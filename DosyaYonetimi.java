import java.io.*;
import java.util.ArrayList;

public class DosyaYonetimi {

    private String dosyaAdi;

    public DosyaYonetimi(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    // Dosyadaki verileri okur
    public ArrayList<String> dosyadanOku() {
        ArrayList<String> veriler = new ArrayList<>();

        try (BufferedReader okuyucu = new BufferedReader(
                new FileReader(dosyaAdi))) {

            String satir;

            while ((satir = okuyucu.readLine()) != null) {
                veriler.add(satir);
            }

        } catch (IOException e) {
            System.out.println("Dosya okunamadı: " + e.getMessage());
        }

        return veriler;
    }

    // Verileri dosyaya kaydeder
    public void dosyayaYaz(ArrayList<String> veriler) {

        try (BufferedWriter yazici = new BufferedWriter(
                new FileWriter(dosyaAdi))) {

            for (String veri : veriler) {
                yazici.write(veri);
                yazici.newLine();
            }

            System.out.println("Veriler başarıyla kaydedildi.");

        } catch (IOException e) {
            System.out.println("Dosyaya yazılamadı: " + e.getMessage());
        }
    }
}
