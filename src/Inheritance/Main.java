package Inheritance;

public class Main  {

    public static void main(String[] args) {
        GeometrikSekil sekil = new GeometrikSekil();
        sekil.setEn(4);
        sekil.setBoy(6);
        System.out.println(sekil); // üst sınıfın toString metodu

        Kare kare = new Kare();
        kare.setEn(5); // üst sınıftan gelen metot
        System.out.println(kare); // alt sınıfta ezilen toString metodu
    }


}
