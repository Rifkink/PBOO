package Pertemuan07;
import java.util.*;

public class Buku {

    static void tampilkanInfo(String judul, String penulis, String tahunterbit) {
        System.out.println("================================");
        System.out.println("Judul Buku : " + judul);
        System.out.println("Pengarang   : " + penulis);
        System.out.println("Tahun Terbit: " + tahunterbit);
        System.out.println("================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String judul, penulis, tahunterbit;
        int n;

        System.out.println("================================");
        System.out.println("<<< Masukkan informasi buku >>>");
        System.out.println("================================");

        System.out.print("Masukkan jumlah buku yang ingin ditambahkan: ");
        n = input.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.println("Masukkan Data Buku Ke-" + (i + 1));
            System.out.println("--------------------------------");

            System.out.print("Judul Buku: ");
            judul = input.nextLine();

            System.out.print("Penulis: ");
            penulis = input.nextLine();

            System.out.print("Tahun Terbit: ");
            tahunterbit = input.nextLine();

            tampilkanInfo(judul, penulis, tahunterbit);
            System.out.println();
        }

        input.close();
    }
}