package Pertemuan08.buah;

public class Fruits {
    String nama;
    String warna;
    String rasa;

    public Fruits(String nama, String warna, String rasa) {
        this.nama = nama;
        this.warna = warna;
        this.rasa = rasa;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna: " + warna);
        System.out.println("Rasa: " + rasa);
    }
}