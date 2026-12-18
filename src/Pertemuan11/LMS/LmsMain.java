
package Pertemuan11.LMS;

import java.util.Scanner;
import java.util.InputMismatchException;

public class LmsMain {

    static Scanner input = new Scanner(System.in);

    static final int MAKS = 100;
    static Materi[] daftarMateri = new Materi[MAKS];
    static int jumlah = 0;

    // =====================================
    // INPUT ANGKA DENGAN EXCEPTION HANDLING
    // =====================================
    static int inputAngka() {

        while (true) {
            try {
                int angka = input.nextInt();
                input.nextLine();
                return angka;

            } catch (InputMismatchException e) {
                System.out.print("Input harus berupa angka! Coba lagi: ");
                input.nextLine();
            }
        }
    }

    // =====================================
    // MENAMBAHKAN MATERI
    // =====================================
    static void tambahMateri() {

        if (jumlah >= MAKS) {
            System.out.println("Daftar materi penuh!");
            return;
        }

        try {
            System.out.println("\n========== PILIH JENIS MATERI ==========");
            System.out.println("1. Materi Teori");
            System.out.println("2. Materi Praktik");
            System.out.println("========================================");
            System.out.print("Pilihan: ");

            int jenis = inputAngka();

            if (jenis != 1 && jenis != 2) {
                throw new IllegalArgumentException(
                    "Jenis materi harus 1 atau 2!"
                );
            }

            System.out.print("Nama Mata Kuliah : ");
            String mataKuliah = input.nextLine();

            System.out.print("Nama Materi      : ");
            String namaMateri = input.nextLine();

            if (mataKuliah.trim().isEmpty() ||
                namaMateri.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Nama mata kuliah dan materi tidak boleh kosong!"
                );
            }

            if (jenis == 1) {

                System.out.print("Jumlah Halaman   : ");
                int halaman = inputAngka();

                if (halaman <= 0) {
                    throw new IllegalArgumentException(
                        "Jumlah halaman harus lebih dari 0!"
                    );
                }

                daftarMateri[jumlah] =
                    new MateriTeori(mataKuliah, namaMateri, halaman);

            } else {

                System.out.print("Tools Praktik    : ");
                String tools = input.nextLine();

                if (tools.trim().isEmpty()) {
                    throw new IllegalArgumentException(
                        "Tools praktik tidak boleh kosong!"
                    );
                }

                daftarMateri[jumlah] =
                    new MateriPraktik(mataKuliah, namaMateri, tools);
            }

            jumlah++;

            System.out.println("\nMateri berhasil ditambahkan!");

        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());

        } finally {
            System.out.println("Proses penambahan materi selesai.");
        }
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
        int pilihan = inputAngka();

        if (pilihan < 1 || pilihan > nomor) {
            System.out.println("Nomor tidak valid!");
            return;
        }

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

            pilihan = inputAngka();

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

        double progres = 0;

        try {
            progres = (double) totalSelesai / jumlah * 100;

        } catch (ArithmeticException e) {
            System.out.println("Tidak dapat menghitung progres belajar.");
        }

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

            pilihan = inputAngka();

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
                    System.out.println(
                        "\nTerima kasih telah menggunakan LMS!"
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}
