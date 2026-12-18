
package Pertemuan12.KUIS2;

public class Bus extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return 10000 * jam;
    }

    @Override
    public String getJenis() {
        return "Bus";
    }

    @Override
    public int getTarif() {
        return 10000;
    }
}
