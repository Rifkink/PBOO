package Pertemuan01;

public class Luaspersegipanjang { 
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }
 public static void main(String[] args) { int panjang = 25;  // nilai panjang
int lebar = 8;    // nilai lebar

int luas = hitungLuas(panjang, lebar); 
    System.out.println("Panjang = " + panjang + ", Lebar = " + lebar);
System.out.println("====================================="); 
        System.out.println("Luas Persegi Panjang = " + luas); 
    }
}

