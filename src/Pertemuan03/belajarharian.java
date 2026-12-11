package Pertemuan03;

import java.util.Scanner;

public class belajarharian {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MINIMUM = 15;
        final int MAKSIMUM = 90;

        String[] aktivitas = {
            "Menyelesaikan target utama hari ini",
            "Mengerjakan tugas prioritas",
            "Melakukan evaluasi harian"
        };

        boolean[] checklist = new boolean[aktivitas.length];
        int totalMenit = 0;
        int pilihan;

        do {
            System.out.println("==============================");
            System.out.println("SISTEM TARGET BELAJAR HARIAN");
            System.out.println("==============================");
            System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
            System.out.println("Red Line Minimum : " + MINIMUM + " menit");
            System.out.println("Red Line Maksimum: " + MAKSIMUM + " menit");
            System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
            System.out.println("1. Lihat Checklist");
            System.out.println("2. Selesaikan Aktivitas");
            System.out.println("3. Lihat Progress Harian");
            System.out.println("4. Keluar");
            System.out.println("==============================");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    for (int i = 0; i < aktivitas.length; i++) {
                        System.out.println(
                            (i + 1) + ". " +
                            (checklist[i] ? "[X] " : "[ ] ") +
                            aktivitas[i]
                        );
                    }
                    break;

                case 2:
                    System.out.print("Nomor aktivitas: ");
                    int nomor = input.nextInt();

                    if (nomor < 1 || nomor > aktivitas.length) {
                        System.out.println("Nomor tidak valid.");
                    } else if (checklist[nomor - 1]) {
                        System.out.println("Aktivitas sudah selesai.");
                    } else {
                        System.out.print("Durasi aktual (menit): ");
                        int menit = input.nextInt();

                        if (menit > 0) {
                            checklist[nomor - 1] = true;
                            totalMenit += menit;
                            System.out.println("Aktivitas berhasil dicatat.");
                        } else {
                            System.out.println("Durasi harus lebih dari 0.");
                        }
                    }
                    break;

                case 3:
                    int selesai = 0;

                    for (boolean status : checklist) {
                        if (status) {
                            selesai++;
                        }
                    }

                    System.out.println("\n=== PROGRESS HARIAN ===");
                    System.out.println(
                        "Checklist: " + selesai + "/" + aktivitas.length + " aktivitas"
                    );
                    System.out.println(
                        "Durasi belajar: " + totalMenit + " menit"
                    );

                    if (totalMenit < MINIMUM) {
                        System.out.println("Target minimum belum tercapai.");
                    } else if (totalMenit <= MAKSIMUM) {
                        System.out.println("Target minimum tercapai.");
                    } else {
                        System.out.println("Melebihi batas ideal.");
                        System.out.println("Pertimbangkan untuk beristirahat.");
                    }
                    break;

                case 4:
                    System.out.println("Sampai jumpa!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}