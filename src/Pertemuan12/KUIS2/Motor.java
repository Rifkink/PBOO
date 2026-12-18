
package Pertemuan12.KUIS2;

public class Motor extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return 2000 * jam;
    }

    @Override
    public String getJenis() {
        return "Motor";
    }

    @Override
    public int getTarif() {
        return 2000;
    }
}
