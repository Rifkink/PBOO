
package Pertemuan10;

public class Pisces extends Hewan {

    public Pisces(String nama, String habitat, String makanan, String caraBerkembangBiak) {
        super(nama, habitat, makanan, caraBerkembangBiak);
    }

    @Override
    public String getKelompok() {
        return "Pisces";
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Kelompok             : " + getKelompok());
        System.out.println("Nama Hewan           : " + getNama());
        System.out.println("Habitat              : " + getHabitat());
        System.out.println("Makanan              : " + getMakanan());
        System.out.println("Cara Berkembang Biak : " + getCaraBerkembangBiak());
        System.out.println("Ciri-ciri            : Bernapas menggunakan insang");
    }
}
