package Pertemuan07;
public class SimpleVariables {

    static int hitungSelesai(int totalMateri, int materiSelesai) {
        int belumSelesai = totalMateri - materiSelesai;

        System.out.println("Total materi       : " + totalMateri);
        System.out.println("Materi selesai     : " + materiSelesai);
        System.out.println("Belum selesai      : " + belumSelesai);

        return belumSelesai;
    }

    public static void main(String[] args) {
        int totalMateri = 5;
        int materiSelesai = 3;

        int hasil = hitungSelesai(totalMateri, materiSelesai);

        System.out.println("Hasil perhitungan : " + hasil);
    }
}