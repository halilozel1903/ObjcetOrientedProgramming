package Polymorphism;

public class Main2 {

    public static void main(String[] args) {

        GeometrikSekil g1 = new GeometrikSekil();
        Kare k1 = new Kare(5);
        Dikdortgen d1 = new Dikdortgen(11,8);

        sekilAlanlariHesapla(g1);
        sekilAlanlariHesapla(k1);
        sekilAlanlariHesapla(d1);


    }

    private static void sekilAlanlariHesapla(Object gelenNesne) {


        // Alt sınıflar üst sınıftan önce kontrol edilmeli. Kare ve Dikdortgen aynı zamanda
        // birer GeometrikSekil olduğu için sıra ters olsaydı bu dallara hiç girilmezdi.
        if (gelenNesne instanceof Kare k){
            System.out.println("Kare alanı : "+k.alanHesapla());
        }else if (gelenNesne instanceof Dikdortgen d){
            System.out.println("Dikdörtgen alanı : "+d.alanHesapla());
        }else if (gelenNesne instanceof GeometrikSekil g){
            System.out.println("Şekil alanı : "+g.alanHesapla());
        }else{
            System.out.println("Bu nesne bir geometrik şekil değil.");
        }
    }
}
