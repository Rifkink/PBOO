
package Pertemuan10;

public abstract class Hewan {

    private String nama;
    protected String habitat;
    private String makanan;
    private String caraBerkembangBiak;

    // Constructor
    public Hewan(String nama, String habitat, String makanan,String caraBerkembangBiak) {
        this.nama = nama;
        this.habitat = habitat;
        this.makanan = makanan;
        this.caraBerkembangBiak = caraBerkembangBiak;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public String getMakanan() {
        return makanan;
    }

    public String getCaraBerkembangBiak() {
        return caraBerkembangBiak;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void setMakanan(String makanan) {
        this.makanan = makanan;
    }

    public void setCaraBerkembangBiak(String caraBerkembangBiak) {
        this.caraBerkembangBiak = caraBerkembangBiak;
    }

    // Abstract Method
    public abstract String getKelompok();

    public abstract void tampilkanInformasi();
}
