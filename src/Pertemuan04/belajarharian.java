package Pertemuan04;
import java.util.Scanner;

public class belajarharian {

    static final int MINIMUM = 15;
    static final int MAKSIMUM = 90;

    static int totalMenit = 0;

    static String[] aktivitas = {
        "Menyelesaikan target utama hari ini",
        "Mengerjakan tugas prioritas",
        "Melakukan evaluasi harian"
    };

    static boolean[] checklist = new boolean[aktivitas.length];

    // FUNCTION MENAMPILKAN MENU
    static void tampilkanMenu() {
        System.out.println("==============================");
        System.out.println("   SISTEM TARGET BELAJAR HARIAN");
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
    }

    // FUNCTION MENAMPILKAN CHECKLIST
    static void tampilkanChecklist(
        String[] daftarAktivitas,
        boolean[] statusChecklist
    ) {
        System.out.println("\n==============================");
        System.out.println("       CHECKLIST AKTIVITAS");
        System.out.println("==============================");

        for (int i = 0; i < daftarAktivitas.length; i++) {
            System.out.println(
                (i + 1) + ". " +
                (statusChecklist[i] ? "[X] " : "[ ] ") +
                daftarAktivitas[i]
            );
        }

        System.out.println("==============================");
    }

    // FUNCTION MENYELESAIKAN AKTIVITAS
    static void selesaikanAktivitas(
        Scanner input,
        String[] daftarAktivitas,
        boolean[] statusChecklist
    ) {
        System.out.println("\n==============================");
        System.out.println("       SELESAIKAN AKTIVITAS");
        System.out.println("==============================");

        System.out.print("Nomor aktivitas: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > daftarAktivitas.length) {
            System.out.println("Nomor tidak valid.");

        } else if (statusChecklist[nomor - 1]) {
            System.out.println("Aktivitas sudah selesai.");

        } else {
            System.out.print("Durasi aktual (menit): ");
            int menit = input.nextInt();

            if (menit > 0) {
                statusChecklist[nomor - 1] = true;
                totalMenit = tambahDurasi(totalMenit, menit);

                System.out.println("Aktivitas berhasil dicatat.");

            } else {
                System.out.println("Durasi harus lebih dari 0.");
            }
        }

        System.out.println("==============================");
    }

    // FUNCTION MENGHITUNG TOTAL DURASI
    static int tambahDurasi(int durasiSebelumnya, int durasiBaru) {
        return durasiSebelumnya + durasiBaru;
    }

    // FUNCTION MENAMPILKAN PROGRESS HARIAN
    static void tampilkanProgress(
        boolean[] statusChecklist,
        String[] daftarAktivitas,
        int durasi,
        int minimum,
        int maksimum
    ) {
        int selesai = 0;

        for (boolean status : statusChecklist) {
            if (status) {
                selesai++;
            }
        }

        System.out.println("\n==============================");
        System.out.println("         PROGRESS HARIAN");
        System.out.println("==============================");

        System.out.println(
            "Checklist      : " + selesai +
            "/" + daftarAktivitas.length
        );

        System.out.println("Durasi belajar : " + durasi + " menit");
        System.out.println("------------------------------");

        if (durasi < minimum) {
            System.out.println("Target minimum belum tercapai.");

        } else if (durasi <= maksimum) {
            System.out.println("Target minimum tercapai.");

        } else {
            System.out.println("Melebihi batas ideal.");
            System.out.println("Pertimbangkan untuk beristirahat.");
        }

        System.out.println("==============================");
    }

    // PROGRAM UTAMA
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            tampilkanMenu();

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    tampilkanChecklist(aktivitas, checklist);
                    break;

                case 2:
                    selesaikanAktivitas(input, aktivitas, checklist);
                    break;

                case 3:
                    tampilkanProgress(
                        checklist,
                        aktivitas,
                        totalMenit,
                        MINIMUM,
                        MAKSIMUM
                    );
                    break;

                case 4:
                    System.out.println("==============================");
                    System.out.println("         SAMPAI JUMPA!");
                    System.out.println("==============================");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}