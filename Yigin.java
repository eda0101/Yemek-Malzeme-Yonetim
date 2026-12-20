
public class Yigin<T> {

    private static class Dugum<T> {
        T veri;
        Dugum<T> sonraki;

        Dugum(T veri) {
            this.veri = veri;
        }
    }

    private Dugum<T> tepe;
    private int boyut;

    // Yığına eleman ekleme
    public void ekle(T veri) {
        Dugum<T> yeni = new Dugum<>(veri);
        yeni.sonraki = tepe;
        tepe = yeni;
        boyut++;
    }

    // En üstteki elemanı çıkarma
    public T cikar() {
        if (tepe == null) {
            return null;
        }

        T veri = tepe.veri;
        tepe = tepe.sonraki;
        boyut--;

        return veri;
    }

    // En üstteki elemanı gösterme
    public T tepeyiGoster() {
        return tepe == null ? null : tepe.veri;
    }

    public boolean bosMu() {
        return tepe == null;
    }

    public int boyut() {
        return boyut;
    }
}

