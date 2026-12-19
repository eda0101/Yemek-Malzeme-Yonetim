
import java.util.ArrayList;

public class OrnekTarifler {

    public static void ekle(TarifListesi liste) {

        int id = 100;

        // KAHVALTI
        id = tarifEkle(liste, id, "Peynirli Omlet", "Kahvaltı", 10,
                "Yumurtaları çırp. Peyniri ekle ve tavada pişir.");

        id = tarifEkle(liste, id, "Patatesli Omlet", "Kahvaltı", 20,
                "Patatesleri küçük doğra. Tavada pişirip yumurtaları ekle.");

        id = tarifEkle(liste, id, "Krep", "Kahvaltı", 20,
                "Un, süt ve yumurtayı karıştır. Tavada ince şekilde pişir.");

        id = tarifEkle(liste, id, "Pankek", "Kahvaltı", 20,
                "Malzemeleri karıştır. Küçük parçalar halinde tavada pişir.");

        id = tarifEkle(liste, id, "Kaşarlı Tost", "Kahvaltı", 10,
                "Ekmeklerin arasına kaşar koy ve tost makinesinde pişir.");

        id = tarifEkle(liste, id, "Sahanda Yumurta", "Kahvaltı", 10,
                "Tereyağını erit. Yumurtaları kırıp pişir.");

        id = tarifEkle(liste, id, "Patates Kızartması", "Kahvaltı", 20,
                "Patatesleri doğra ve uygun şekilde kızart.");

        id = tarifEkle(liste, id, "Sucuklu Yumurta", "Kahvaltı", 15,
                "Sucukları tavada pişir. Üzerine yumurtaları kır.");

        id = tarifEkle(liste, id, "Menemenli Ekmek", "Kahvaltı", 15,
                "Menemeni hazırla ve kızarmış ekmekle servis et.");

        id = tarifEkle(liste, id, "Fransız Tostu", "Kahvaltı", 15,
                "Ekmekleri yumurtalı süt karışımına batırıp tavada pişir.");

        // ÇORBA
        id = tarifEkle(liste, id, "Ezogelin Çorbası", "Çorba", 40,
                "Mercimek, bulgur ve pirinci pişir. Baharatlarla tatlandır.");

        id = tarifEkle(liste, id, "Yayla Çorbası", "Çorba", 35,
                "Pirinci haşla. Yoğurtlu karışımı ekleyip pişir.");

        id = tarifEkle(liste, id, "Tarhana Çorbası", "Çorba", 30,
                "Tarhanayı suyla aç. Salçalı karışımla pişir.");

        id = tarifEkle(liste, id, "Domates Çorbası", "Çorba", 25,
                "Domatesleri pişir. Un ve su ekleyerek kıvam ver.");

        id = tarifEkle(liste, id, "Tavuk Suyu Çorbası", "Çorba", 40,
                "Tavuğu haşla. Didikleyip suyuyla birlikte pişir.");

        id = tarifEkle(liste, id, "Şehriye Çorbası", "Çorba", 25,
                "Salçayı kavur. Şehriye ve su ekleyip pişir.");

        id = tarifEkle(liste, id, "Sebze Çorbası", "Çorba", 35,
                "Sebzeleri doğra. Yumuşayana kadar haşla ve karıştır.");

        id = tarifEkle(liste, id, "Mantar Çorbası", "Çorba", 30,
                "Mantarları pişir. Sütlü karışımı ekleyip kıvam alana kadar pişir.");

        id = tarifEkle(liste, id, "Brokoli Çorbası", "Çorba", 30,
                "Brokolileri haşla. Blenderdan geçirip baharatlandır.");

        id = tarifEkle(liste, id, "Düğün Çorbası", "Çorba", 45,
                "Et suyunu hazırla. Terbiyesini ekleyerek pişir.");

        // ANA YEMEK
        id = tarifEkle(liste, id, "Karnıyarık", "Ana Yemek", 60,
                "Patlıcanları hazırla. Kıymalı harçla doldurup fırında pişir.");

        id = tarifEkle(liste, id, "Kuru Fasulye", "Ana Yemek", 60,
                "Fasulyeleri haşla. Salçalı soğanlı karışımla pişir.");

        id = tarifEkle(liste, id, "Tavuk Sote", "Ana Yemek", 35,
                "Tavuk ve sebzeleri doğra. Tavada birlikte pişir.");

        id = tarifEkle(liste, id, "İçli Köfte", "Ana Yemek", 60,
                "Bulgurlu dış harcı hazırla. İç harçla doldurup pişir.");

        id = tarifEkle(liste, id, "İmam Bayıldı", "Ana Yemek", 50,
                "Patlıcanları soğanlı domatesli harçla doldurup pişir.");

        id = tarifEkle(liste, id, "Etli Nohut", "Ana Yemek", 60,
                "Nohut ve eti soğanlı salçalı karışımla pişir.");

        id = tarifEkle(liste, id, "Kıymalı Makarna", "Ana Yemek", 25,
                "Makarnayı haşla. Kıymalı sos hazırlayıp birleştir.");

        id = tarifEkle(liste, id, "Sebzeli Pilav", "Ana Yemek", 30,
                "Sebzeleri kavur. Pirinç ve su ekleyerek pişir.");

        id = tarifEkle(liste, id, "Fırında Tavuk", "Ana Yemek", 60,
                "Tavukları baharatla. Sebzelerle fırında pişir.");

        id = tarifEkle(liste, id, "Mercimek Köftesi", "Ana Yemek", 40,
                "Mercimeği haşla. Bulgur ve baharatlarla yoğur.");

        // TATLI
        id = tarifEkle(liste, id, "Sütlaç", "Tatlı", 40,
                "Pirinçleri haşla. Süt ve şeker ekleyip pişir.");

        id = tarifEkle(liste, id, "Revani", "Tatlı", 45,
                "Revani hamurunu hazırla. Fırında pişirip şerbet dök.");

        id = tarifEkle(liste, id, "Kazandibi", "Tatlı", 45,
                "Sütlü tatlı karışımını pişir. Altını hafifçe kızart.");

        id = tarifEkle(liste, id, "Brownie", "Tatlı", 35,
                "Çikolatalı hamuru hazırla. Fırında kontrollü pişir.");

        id = tarifEkle(liste, id, "İrmik Helvası", "Tatlı", 30,
                "İrmiği tereyağında kavur. Şerbetini ekleyip dinlendir.");

        id = tarifEkle(liste, id, "Muhallebi", "Tatlı", 25,
                "Süt, şeker ve nişastayı karıştırarak pişir.");

        id = tarifEkle(liste, id, "Un Helvası", "Tatlı", 30,
                "Unu tereyağında kavur. Şerbetini ekleyip karıştır.");

        id = tarifEkle(liste, id, "Elmalı Kurabiye", "Tatlı", 40,
                "Elmalı iç harcı hazırla. Hamura koyup fırında pişir.");

        id = tarifEkle(liste, id, "Mozaik Pasta", "Tatlı", 25,
                "Bisküvileri kakaolu karışımla birleştir. Soğutarak dinlendir.");

        id = tarifEkle(liste, id, "Şekerpare", "Tatlı", 40,
                "Hamuru şekillendir. Fırında pişirip şerbetle buluştur.");

        // SALATA
        id = tarifEkle(liste, id, "Çoban Salata", "Salata", 15,
                "Domates, salatalık ve biberi doğra. Limonla tatlandır.");

        id = tarifEkle(liste, id, "Mevsim Salata", "Salata", 15,
                "Mevsim yeşilliklerini doğra. Sosunu ekleyip karıştır.");

        id = tarifEkle(liste, id, "Kısır", "Salata", 30,
                "Bulguru sıcak suyla şişir. Salça ve yeşillikleri ekle.");

        id = tarifEkle(liste, id, "Makarna Salatası", "Salata", 25,
                "Makarnayı haşla. Sebzeler ve yoğurtla karıştır.");

        id = tarifEkle(liste, id, "Patates Salatası", "Salata", 30,
                "Patatesleri haşla. Soğan ve yeşilliklerle karıştır.");

        id = tarifEkle(liste, id, "Gavurdağı Salatası", "Salata", 20,
                "Domates ve sebzeleri küçük doğra. Ceviz ve sos ekle.");

        id = tarifEkle(liste, id, "Ton Balıklı Salata", "Salata", 15,
                "Yeşillikleri doğra. Ton balığı ve limon ekle.");

        id = tarifEkle(liste, id, "Roka Salatası", "Salata", 10,
                "Rokayı yıka. Limon ve zeytinyağıyla karıştır.");

        id = tarifEkle(liste, id, "Yoğurtlu Havuç Salatası", "Salata", 20,
                "Havuçları rendeleyip pişir. Soğuyunca yoğurtla karıştır.");

        id = tarifEkle(liste, id, "Bulgur Salatası", "Salata", 25,
                "Bulguru şişir. Yeşillik ve baharatlarla karıştır.");
    }

    private static int tarifEkle(
            TarifListesi liste,
            int id,
            String ad,
            String kategori,
            int sure,
            String yapilis) {

        if (liste.adaGoreAra(ad) != null) {
            return id;
        }

        Tarif tarif = new Tarif(
                id,
                ad,
                kategori,
                sure,
                "",
                yapilis,
                ""
        );

        liste.ekle(tarif);

        return id + 1;
    }
}

