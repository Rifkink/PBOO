
package Pertemuan10;

public class Mamalia extends Hewan {

    public Mamalia(String nama, String habitat, String makanan, String caraBerkembangBiak) {
        super(nama, habitat, makanan, caraBerkembangBiak);
    }

    @Override
    public String getKelompok() {
        return "Mamalia";
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Kelompok             : " + getKelompok());
        System.out.println("Nama Hewan           : " + getNama());
        System.out.println("Habitat              : " + getHabitat());
        System.out.println("Makanan              : " + getMakanan());
        System.out.println("Cara Berkembang Biak : " + getCaraBerkembangBiak());
        System.out.println("Ciri-ciri            : Memiliki kelenjar susu dan rambut");
    }
}
