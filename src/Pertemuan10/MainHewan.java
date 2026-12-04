
package Pertemuan10;

import java.util.Scanner;

public class MainHewan {

    // Method menambahkan data hewan
    public static int tambahHewan(
            Scanner input, Hewan[] daftarHewan, int jumlahHewan) {

        System.out.println("\nPILIH KELOMPOK HEWAN");
        System.out.println("1. Mamalia");
        System.out.println("2. Reptil");
        System.out.println("3. Amfibi");
        System.out.println("4. Aves");
        System.out.println("5. Pisces");
        System.out.print("Pilih kelompok: ");

        int pilihan = input.nextInt();
        input.nextLine();

        if (pilihan < 1 || pilihan > 5) {
            System.out.println("Kelompok tidak valid!");
            return jumlahHewan;
        }

        System.out.print("Masukkan nama hewan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitat = input.nextLine();

        System.out.print("Masukkan makanan: ");
        String makanan = input.nextLine();

        System.out.print("Cara berkembang biak: ");
        String cara = input.nextLine();

        Hewan hewan = null;

        switch (pilihan) {
            case 1:
                hewan = new Mamalia(nama, habitat, makanan, cara);
                break;

            case 2:
                hewan = new Reptil(nama, habitat, makanan, cara);
                break;

            case 3:
                hewan = new Amfibi(nama, habitat, makanan, cara);
                break;

            case 4:
                hewan = new Aves(nama, habitat, makanan, cara);
                break;

            case 5:
                hewan = new Pisces(nama, habitat, makanan, cara);
                break;
        }

        daftarHewan[jumlahHewan] = hewan;
        jumlahHewan++;

        System.out.println("\nData hewan berhasil ditambahkan!");

        return jumlahHewan;
    }

    // Method menampilkan semua hewan
    public static void tampilkanSemua(
            Hewan[] daftarHewan, int jumlahHewan) {

        if (jumlahHewan == 0) {
            System.out.println("\nBelum ada data hewan!");
            return;
        }

        for (int i = 0; i < jumlahHewan; i++) {
            tampilkanDetail(daftarHewan[i]);
        }
    }

    // Method menampilkan hewan berdasarkan kelompok
    public static void tampilkanKelompok(
            Hewan[] daftarHewan, int jumlahHewan, String kelompok) {

        boolean ditemukan = false;

        for (int i = 0; i < jumlahHewan; i++) {

            if (daftarHewan[i].getKelompok().equals(kelompok)) {
                tampilkanDetail(daftarHewan[i]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println(
                "\nData kelompok " + kelompok + " tidak ditemukan!"
            );
        }
    }

    // Method menampilkan informasi hewan
    public static void tampilkanDetail(Hewan h) {

        System.out.println("\n--------------------------------");
        System.out.println("INFORMASI HEWAN");
        System.out.println("--------------------------------");

        h.tampilkanInformasi();

        System.out.println("--------------------------------");
    }

    // Method utama
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat array hewan
        Hewan[] daftarHewan = new Hewan[100];

        int jumlahHewan = 0;
        int pilihan;

        do {
            System.out.println("\n================================");
            System.out.println("    PROGRAM POLIMORFISME HEWAN");
            System.out.println("================================");
            System.out.println("1. Tambah Data Hewan");
            System.out.println("2. Tampilkan Semua Hewan");
            System.out.println("3. Tampilkan Berdasarkan Kelompok");
            System.out.println("0. Keluar");
            System.out.println("================================");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    if (jumlahHewan < daftarHewan.length) {
                        jumlahHewan = tambahHewan(
                            input, daftarHewan, jumlahHewan
                        );
                    } else {
                        System.out.println(
                            "Kapasitas data sudah penuh!"
                        );
                    }
                    break;

                case 2:
                    tampilkanSemua(daftarHewan, jumlahHewan);
                    break;

                case 3:
                    System.out.println("\nPILIH KELOMPOK");
                    System.out.println("1. Mamalia");
                    System.out.println("2. Reptil");
                    System.out.println("3. Amfibi");
                    System.out.println("4. Aves");
                    System.out.println("5. Pisces");
                    System.out.print("Pilih kelompok: ");

                    int kelompok = input.nextInt();
                    input.nextLine();

                    switch (kelompok) {

                        case 1:
                            tampilkanKelompok(
                                daftarHewan, jumlahHewan, "Mamalia"
                            );
                            break;

                        case 2:
                            tampilkanKelompok(
                                daftarHewan, jumlahHewan, "Reptil"
                            );
                            break;

                        case 3:
                            tampilkanKelompok(
                                daftarHewan, jumlahHewan, "Amfibi"
                            );
                            break;

                        case 4:
                            tampilkanKelompok(
                                daftarHewan, jumlahHewan, "Aves"
                            );
                            break;

                        case 5:
                            tampilkanKelompok(
                                daftarHewan, jumlahHewan, "Pisces"
                            );
                            break;

                        default:
                            System.out.println("Pilihan tidak valid!");
                    }
                    break;

                case 0:
                    System.out.println(
                        "\nProgram selesai. Terima kasih!"
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}
