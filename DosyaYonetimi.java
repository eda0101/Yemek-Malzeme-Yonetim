
import java.io.*;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;

public class DosyaYonetimi {

    private String dosyaAdi;

    public DosyaYonetimi(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    // DOSYADAKİ VERİLERİ OKUMA
    public ArrayList<String> dosyadanOku() {

        ArrayList<String> veriler = new ArrayList<>();

        File dosya = new File(dosyaAdi);

        if (!dosya.exists()) {
            try {
                dosya.createNewFile();
                System.out.println("Yeni veri dosyası oluşturuldu.");
            } catch (IOException e) {
                System.out.println("Dosya oluşturulamadı: " + e.getMessage());
            }

            return veriler;
        }

        try (BufferedReader okuyucu = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(dosya),
                        StandardCharsets.UTF_8))) {

            String satir;

            while ((satir = okuyucu.readLine()) != null) {
                if (!satir.trim().isEmpty()) {
                    veriler.add(satir);
                }
            }

        } catch (IOException e) {
            System.out.println("Dosya okunamadı: " + e.getMessage());
        }

        return veriler;
    }

    // VERİLERİ DOSYAYA KAYDETME
    public void dosyayaYaz(ArrayList<String> veriler) {

        try (BufferedWriter yazici = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(dosyaAdi),
                        StandardCharsets.UTF_8))) {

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
