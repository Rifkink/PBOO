
package Pertemuan10;

public class Amfibi extends Hewan {

    public Amfibi(String nama, String habitat, String makanan, String caraBerkembangBiak) {
        super(nama, habitat, makanan, caraBerkembangBiak);
    }

    @Override
    public String getKelompok() {
        return "Amfibi";
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Kelompok             : " + getKelompok());
        System.out.println("Nama Hewan           : " + getNama());
        System.out.println("Habitat              : " + getHabitat());
        System.out.println("Makanan              : " + getMakanan());
        System.out.println("Cara Berkembang Biak : " + getCaraBerkembangBiak());
        System.out.println("Ciri-ciri            : Umumnya mengalami metamorfosis");
    }
}
