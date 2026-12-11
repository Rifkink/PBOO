package Pertemuan06;
import java.util.Scanner;

public class belajarhh {
    static Scanner input = new Scanner(System.in);
    static final int MAKS = 100;
    static Materi[] daftarMateri = new Materi[MAKS];
    static int jumlah = 0;

    // Menambahkan materi
    static void tambahMateri() {
        if (jumlah >= MAKS) {
            System.out.println("Daftar materi penuh!");
            return;
        }
        System.out.print("Nama mata kuliah: ");
        String mataKuliah = input.nextLine();
        System.out.print("Nama materi: ");
        String namaMateri = input.nextLine();

        // Memanggil constructor Materi
        daftarMateri[jumlah] = new Materi(mataKuliah, namaMateri);
        jumlah++;
        System.out.println("Materi berhasil ditambahkan!");
    }

    // Menampilkan semua materi
    static void lihatMateri() {
        if (jumlah == 0) {
            System.out.println("Belum ada materi.");
            return;
        }
        System.out.println("\n========== DAFTAR MATERI ==========");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nNomor        : " + (i + 1));
            // Memanggil getter
            System.out.println("Mata Kuliah  : " + daftarMateri[i].getMataKuliah());
            System.out.println("Materi       : " + daftarMateri[i].getNamaMateri());
            System.out.println("Status       : " + (daftarMateri[i].isSelesai() ? "Selesai" : "Belum selesai"));
            System.out.println("-----------------------------------");
        }
    }

    // Menandai materi selesai
    static void tandaiSelesai() {
        if (jumlah == 0) {
            System.out.println("Belum ada materi.");
            return;
        }
        lihatMateri();
        System.out.print("Nomor materi yang selesai: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor >= 1 && nomor <= jumlah) {
            // Memanggil setter
            daftarMateri[nomor - 1].setSelesai(true);
            System.out.println("Materi berhasil diselesaikan!");
        } else {
            System.out.println("Nomor tidak valid.");
        }
    }

    // Menampilkan laporan belajar
    static void laporanBelajar() {
        int totalSelesai = 0;
        for (int i = 0; i < jumlah; i++) {
            if (daftarMateri[i].isSelesai()) {
                totalSelesai++;
            }
        }

        double progres = 0;
        if (jumlah > 0) {
            progres = (double) totalSelesai / jumlah * 100;
        }

        System.out.println("\n========== LAPORAN BELAJAR ==========");
        System.out.println("Total Materi   : " + jumlah);
        System.out.println("Materi Selesai : " + totalSelesai);
        System.out.println("Belum Selesai  : " + (jumlah - totalSelesai));
        System.out.printf("Progres Belajar: %.2f%%%n", progres);
        System.out.println("====================================");
    }

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n====================================");
            System.out.println("     SISTEM MANAJEMEN PEMBELAJARAN");
            System.out.println("====================================");
            System.out.println("1. Tambah Materi");
            System.out.println("2. Lihat Materi");
            System.out.println("3. Tandai Materi Selesai");
            System.out.println("4. Laporan Belajar");
            System.out.println("0. Keluar");
            System.out.println("====================================");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahMateri();
                    break;
                case 2:
                    lihatMateri();
                    break;
                case 3:
                    tandaiSelesai();
                    break;
                case 4:
                    laporanBelajar();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);

        input.close();
    }
}