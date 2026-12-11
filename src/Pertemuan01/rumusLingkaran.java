package Pertemuan01;
public class rumusLingkaran {
    // Method untuk menghitung luas lingkaran
    static double hitungLuas(double r) {
        // ekspresi
        return Math.PI * Math.pow(r, 2); // π * r^2
    }

    // Method untuk menghitung keliling lingkaran
    static double hitungKeliling(double r) {
        // ekspresi
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        // Tipe data dan variabel
        double jariJari = 25; // variabel untuk menyimpan jari-jari lingkaran

        // Panggil method dan simpan hasil ke variabel
        double keliling = hitungKeliling(jariJari);

        // Hasil
        System.out.println("Jari-jari = " + jariJari);
        System.out.println("=====================================");
        System.out.println("Keliling Lingkaran = " + keliling);
    }
}