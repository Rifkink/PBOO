
package Pertemuan10;

public class Aves extends Hewan {

    public Aves(String nama, String habitat, String makanan, String caraBerkembangBiak) {
        super(nama, habitat, makanan, caraBerkembangBiak);
    }

    @Override
    public String getKelompok() {
        return "Aves";
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Kelompok             : " + getKelompok());
        System.out.println("Nama Hewan           : " + getNama());
        System.out.println("Habitat              : " + getHabitat());
        System.out.println("Makanan              : " + getMakanan());
        System.out.println("Cara Berkembang Biak : " + getCaraBerkembangBiak());
        System.out.println("Ciri-ciri            : Memiliki bulu, sayap, dan paruh");
    }
}
