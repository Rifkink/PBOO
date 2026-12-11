package Pertemuan07;
class Materi {

    String mataKuliah;
    String namaMateri;
    boolean selesai;

    Materi(String mataKuliah, String namaMateri) {
        this.mataKuliah = mataKuliah;
        this.namaMateri = namaMateri;
        this.selesai = false;
    }

    void tampilkanMateri() {
        System.out.println("Mata Kuliah : " + mataKuliah);
        System.out.println("Nama Materi : " + namaMateri);
        System.out.println("Status      : " +
                (selesai ? "Selesai" : "Belum selesai"));
    }
}

public class ReferenceVariables {

    static void tampilkan(Materi data) {
        System.out.println("============================");
        System.out.println("    <<< DATA MATERI >>>");
        System.out.println("============================");

        data.tampilkanMateri();
    }

    public static void main(String[] args) {
        Materi materi1 = new Materi("PBO", "Enkapsulasi");

        tampilkan(materi1);
    }
}