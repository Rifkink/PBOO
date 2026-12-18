
package Pertemuan12.KUIS2;

public class Mobil extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return 5000 * jam;
    }

    @Override
    public String getJenis() {
        return "Mobil";
    }

    @Override
    public int getTarif() {
        return 5000;
    }
}
