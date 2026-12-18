package Pertemuan11.LMS;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Pembagian{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break; // Keluar dari loop jika pembagian berhasil

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                sc.nextLine(); // Membersihkan sisa input yang salah di buffer Scanner

            } catch (ArithmeticException e) {
                System.out.println("Error: Pembagi (b) tidak boleh bernilai 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}