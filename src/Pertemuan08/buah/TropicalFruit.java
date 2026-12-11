package Pertemuan08.buah;

public class TropicalFruit extends Fruits {
    public TropicalFruit(String nama, String warna, String rasa) {
        super(nama, warna, rasa);
    }

    public void iklim() {
        System.out.println("Iklim: Tropis");
    }
}