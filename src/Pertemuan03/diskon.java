package Pertemuan03;
import java.util.Scanner;

public class diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian: Rp");
        double pembelian = input.nextDouble();

        double diskon;

        if (pembelian >= 200000) {
            diskon = 0.20;
        } else if (pembelian >= 100000) {
            diskon = 0.10;
        } else {
            diskon = 0;
        }

        double potongan = pembelian * diskon;
        double totalBayar = pembelian - potongan;

        System.out.println("Jumlah pembelian: Rp" + pembelian);
        System.out.println("Diskon: " + (diskon * 100) + "%");
        System.out.println("Potongan harga: Rp" + potongan);
        System.out.println("Total pembayaran: Rp" + totalBayar);

        input.close();
    }
}