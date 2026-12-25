package Inheritance;

public class Kare extends GeometrikSekil{


    // Karenin kenarları eşittir, biri değişince diğeri de değişir.
    @Override
    public void setEn(int en) {
        super.setEn(en);
        super.setBoy(en);
    }

    @Override
    public void setBoy(int boy) {
        setEn(boy);
    }

    @Override
    public String toString() {

       // return super.toString(); // Üst sınıftaki değeri döndür.

        return "Karenin bir kenarı :"+this.getBoy(); // override edip yeni değeri döndür.
    }
}
