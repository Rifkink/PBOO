package Pertemuan07;
import java.util.*;

public class Mahasiswa {

    private int nim, nilaitugas, nilaiuts, nilaiuas;
    private String nama;

    public Mahasiswa(int nim, String nama, int nilaitugas, int nilaiuts, int nilaiuas) {
        this.nim = nim;
        this.nama = nama;
        this.nilaitugas = nilaitugas;
        this.nilaiuts = nilaiuts;
        this.nilaiuas = nilaiuas;
    }

    public void setnim(int nim) {
        this.nim = nim;
        return;
    }

    public void setnilaitugas(int nilaitugas) {
        this.nilaitugas = nilaitugas;
        return;
    }

    public void setnilaiuts(int nilaiuts) {
        this.nilaiuts = nilaiuts;
        return;
    }

    public void setnilaiuas(int nilaiuas) {
        this.nilaiuas = nilaiuas;
        return;
    }

    public void setnama(String nama) {
        this.nama = nama;
        return;
    }

    public String getnama() {
        return nama;
    }

    public int getnim() {
        return nim;
    }

    public int getnilaitugas() {
        return nilaitugas;
    }

    public int getnlaiuts() {
        return nilaiuts;
    }

    public int getnilaiuas() {
        return nilaiuas;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("<<< KELOLA NILAI MAHASISWA >>>");
        System.out.println("===================================");

        System.out.print("Masukkan Nama Mahasiswa : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nim Mahasiswa : ");
        int nim = input.nextInt();

        System.out.print("Masukkan Nilai Tugas : ");
        int nilaitugas = input.nextInt();

        System.out.print("Masukkan Nilai UTS : ");
        int nilaiuts = input.nextInt();

        System.out.print("Masukkan Nilai UAS : ");
        int nilaiuas = input.nextInt();

        Mahasiswa mahasiswa = new Mahasiswa(nim, nama, nilaitugas, nilaiuts, nilaiuas);

        System.out.println("\nNama Mahasiswa : " + mahasiswa.getnama());

        input.close();
    }
}