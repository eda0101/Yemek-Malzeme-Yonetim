
public class Kuyruk<T> {

    private static class Dugum<T> {
        T veri;
        Dugum<T> sonraki;

        Dugum(T veri) {
            this.veri = veri;
        }
    }

    private Dugum<T> bas;
    private Dugum<T> son;
    private int boyut;

    // Kuyruğa eleman ekleme
    public void ekle(T veri) {
        Dugum<T> yeni = new Dugum<>(veri);

        if (son == null) {
            bas = yeni;
            son = yeni;
        } else {
            son.sonraki = yeni;
            son = yeni;
        }

        boyut++;
    }

    // Kuyruğun başındaki elemanı çıkarma
    public T cikar() {
        if (bas == null) {
            return null;
        }

        T veri = bas.veri;
        bas = bas.sonraki;

        if (bas == null) {
            son = null;
        }

        boyut--;
        return veri;
    }

    // Sıradaki elemanı gösterme
    public T siradakiniGoster() {
        return bas == null ? null : bas.veri;
    }

    public boolean bosMu() {
        return bas == null;
    }

    public int boyut() {
        return boyut;
    }
}
