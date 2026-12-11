package Pertemuan05;
import java.util.Scanner;

public class belajarbr {

    static Scanner input = new Scanner(System.in);
    static final int MAKS = 100;

    static String[] mataKuliah = new String[MAKS];
    static String[] materi = new String[MAKS];
    static boolean[] selesai = new boolean[MAKS];

    static int jumlah = 0;

    static void tambahMateri() {
        if (jumlah >= MAKS) {
            System.out.println("Daftar Materi Penuh !!!");
            return;
        }

        System.out.print("Nama Mata Pelajaran: ");
        mataKuliah[jumlah] = input.nextLine();

        System.out.print("Nama materi: ");
        materi[jumlah] = input.nextLine();

        selesai[jumlah] = false;
        jumlah++;

        System.out.println("Materi berhasil ditambahkan!");
    }

    static void lihatMateri() {
        if (jumlah == 0) {
            System.out.println("Belum ada materi.");
            return;
        }

        System.out.println("\n========== DAFTAR MATERI ==========");

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nNomor      : " + (i + 1));
            System.out.println("Mata Pelajaran : " + mataKuliah[i]);
            System.out.println("Materi     : " + materi[i]);
            System.out.println("Status     : " + (selesai[i] ? "Selesai" : "Belum selesai"));
            System.out.println("-----------------------------------");
        }
    }

    static void tandaiSelesai() {
        lihatMateri();

        if (jumlah == 0) return;

        System.out.print("Nomor materi yang selesai: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor >= 1 && nomor <= jumlah) {
            selesai[nomor - 1] = true;
            System.out.println("Materi berhasil diselesaikan!");
        } else {
            System.out.println("Nomor tidak valid.");
        }
    }

    static void laporanBelajar() {
        int totalSelesai = 0;

        for (int i = 0; i < jumlah; i++) {
            if (selesai[i]) totalSelesai++;
        }

        double progres = jumlah == 0 ? 0 : (double) totalSelesai / jumlah * 100;

        System.out.println("\n========= LAPORAN BELAJAR =========");
        System.out.println("Total Materi     : " + jumlah);
        System.out.println("Materi Selesai   : " + totalSelesai);
        System.out.println("Belum Selesai    : " + (jumlah - totalSelesai));
        System.out.printf("Progres Belajar: %.2f%%\n", progres);
        System.out.println("===================================");
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n===================================");
            System.out.println("   SISTEM MANAJEMEN PEMBELAJARAN");
            System.out.println("===================================");
            System.out.println("1. Tambah Materi");
            System.out.println("2. Lihat Materi");
            System.out.println("3. Tandai Materi Selesai");
            System.out.println("4. Laporan Belajar");
            System.out.println("0. Keluar");
            System.out.println("===================================");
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