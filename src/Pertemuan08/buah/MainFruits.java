package Pertemuan08.buah;

public class MainFruits {
    public static void main(String[] args) {
        Mango mangga = new Mango();
        Banana pisang = new Banana();
        Papaya pepaya = new Papaya();

        System.out.println("=====================================");
        System.out.println("BUAH IKLIM TROPIS");
        System.out.println("=====================================");
        mangga.tampilkanInfo();
        mangga.iklim();
        mangga.jenisBuah();
        System.out.println("-------------------------------------");
        pisang.tampilkanInfo();
        pisang.iklim();
        pisang.jenisBuah();
        System.out.println("-------------------------------------");
        pepaya.tampilkanInfo();
        pepaya.iklim();
        pepaya.jenisBuah();
        System.out.println("=====================================");
    }
}