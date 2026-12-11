package Pertemuan02;

import java.util.Scanner;

public class Tabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double r, t, luas;

        System.out.print("masukkan jari jari tabung: ");
        r = input.nextDouble();
        System.out.print("masukkan tinggi tabung: ");
        t = input.nextDouble();

        luas = 2 * Math.PI * r * (r + t);

        System.out.println("hasilnya: " + luas);
        input.close();
    }
}