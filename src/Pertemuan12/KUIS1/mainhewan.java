package Pertemuan12.KUIS1;

import java.util.*;

public class mainhewan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===============================");
        System.out.println(" <<< PROGRAM SUARA HEWAN >>> ");
        System.out.println("===============================");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.println("===============================");
        try {
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            Hewan hewan;

            if (pilihan == 1) {
                hewan = new kucing();
                System.out.println("Hewan yang dipilih : Kucing");

            } else if (pilihan == 2) {
                hewan = new anjing();
                System.out.println("Hewan yang dipilih : Anjing");

            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
                return;
            }

            System.out.print("Suara hewan : ");
            hewan.suara();
            System.out.println("===============================");


        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }

        input.close();
    }
}
