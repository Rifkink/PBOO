package Pertemuan11.LMS;

import java.util.Scanner;

public class LmsMain {

    static Scanner input = new Scanner(System.in);

    static final int MAKS = 100;
    static Materi[] daftarMateri = new Materi[MAKS];
    static int jumlah = 0;

    // =====================================
    // MENAMBAHKAN MATERI
    // =====================================
    static void tambahMateri() {

        if (jumlah >= MAKS) {
            System.out.println("Daftar materi penuh!");
            return;
        }

        System.out.println("\n========== PILIH JENIS MATERI ==========");
        System.out.println("1. Materi Teori");
        System.out.println("2. Materi Praktik");
        System.out.println("========================================");
        System.out.print("Pilihan: ");

        int jenis = input.nextInt();
        input.nextLine();

        if (jenis != 1 && jenis != 2) {
            System.out.println("Jenis materi tidak valid!");
            return;
        }

        System.out.print("Nama Mata Kuliah : ");
        String mataKuliah = input.nextLine();

        System.out.print("Nama Materi      : ");
        String namaMateri = input.nextLine();

        if (jenis == 1) {

            System.out.print("Jumlah Halaman   : ");
            int halaman = input.nextInt();
            input.nextLine();

            daftarMateri[jumlah] =
                new MateriTeori(mataKuliah, namaMateri, halaman);

        } else {

            System.out.print("Tools Praktik    : ");
            String tools = input.nextLine();

            daftarMateri[jumlah] =
                new MateriPraktik(mataKuliah, namaMateri, tools);
        }

        jumlah++;

        System.out.println("\nMateri berhasil ditambahkan!");
    }


    // =====================================
    // MENAMPILKAN SEMUA MATERI
    // =====================================
    static void lihatMateri() {

        if (jumlah == 0) {
            System.out.println("\nBelum ada materi.");
            return;
        }

        System.out.println("\n============== DAFTAR MATERI ==============");

        for (int i = 0; i < jumlah; i++) {

            Materi m = daftarMateri[i];

            System.out.println("\n-------------------------------------------");
            System.out.println("Nomor       : " + (i + 1));
            System.out.println("Mata Kuliah : " + m.getMataKuliah());
            System.out.println("Nama Materi : " + m.getNamaMateri());

            // Penerapan Polimorfisme
            m.tampilkanDetail();

            System.out.println("Status      : "
                + (m.isSelesai() ? "Selesai" : "Belum Selesai"));
        }

        System.out.println("-------------------------------------------");
    }


    // =====================================
    // MENANDAI MATERI SELESAI
    // =====================================
    static void tandaiSelesai() {

        if (jumlah == 0) {
            System.out.println("\nBelum ada materi.");
            return;
        }

        int nomor = 0;

        System.out.println("\n========== MATERI BELUM SELESAI ==========");

        for (int i = 0; i < jumlah; i++) {

            if (!daftarMateri[i].isSelesai()) {

                nomor++;

                System.out.println(nomor + ". ["
                    + daftarMateri[i].getKategori() + "] "
                    + daftarMateri[i].getMataKuliah()
                    + " - " + daftarMateri[i].getNamaMateri());
            }
        }

        if (nomor == 0) {
            System.out.println("Semua materi sudah selesai!");
            return;
        }

        System.out.print("\nPilih nomor materi: ");
        int pilihan = input.nextInt();
        input.nextLine();

        nomor = 0;

        for (int i = 0; i < jumlah; i++) {

            if (!daftarMateri[i].isSelesai()) {

                nomor++;

                if (nomor == pilihan) {

                    daftarMateri[i].setSelesai(true);

                    System.out.println("\nMateri berhasil diselesaikan!");
                    return;
                }
            }
        }

        System.out.println("Nomor tidak valid.");
    }


    // =====================================
    // MENU DAFTAR MATERI
    // =====================================
    static void menuDaftarMateri() {

        int pilihan;

        do {

            System.out.println("\n========== MENU DAFTAR MATERI ==========");
            System.out.println("1. Tandai Materi Selesai");
            System.out.println("2. Lihat Semua Materi");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.println("========================================");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    tandaiSelesai();
                    break;

                case 2:
                    lihatMateri();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);
    }


    // =====================================
    // LAPORAN BELAJAR
    // =====================================
    static void laporanBelajar() {

        int totalSelesai = 0;

        for (int i = 0; i < jumlah; i++) {

            if (daftarMateri[i].isSelesai()) {
                totalSelesai++;
            }
        }

        int belumSelesai = jumlah - totalSelesai;

        double progres = jumlah > 0
            ? (double) totalSelesai / jumlah * 100
            : 0;

        System.out.println("\n========== LAPORAN BELAJAR ==========");
        System.out.println("Total Materi   : " + jumlah);
        System.out.println("Materi Selesai : " + totalSelesai);
        System.out.println("Belum Selesai  : " + belumSelesai);
        System.out.printf("Progres Belajar: %.2f%%%n", progres);
        System.out.println("=====================================");
    }


    // =====================================
    // PROGRAM UTAMA
    // =====================================
    public static void main(String[] args) {

        int pilihan;

        do {

            System.out.println("\n========================================");
            System.out.println("       SISTEM MANAJEMEN PEMBELAJARAN");
            System.out.println("========================================");
            System.out.println("1. Tambah Materi");
            System.out.println("2. Daftar Materi");
            System.out.println("3. Laporan Belajar");
            System.out.println("0. Keluar");
            System.out.println("========================================");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    tambahMateri();
                    break;

                case 2:
                    menuDaftarMateri();
                    break;

                case 3:
                    laporanBelajar();
                    break;

                case 0:
                    System.out.println("\nTerima kasih telah menggunakan LMS!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}