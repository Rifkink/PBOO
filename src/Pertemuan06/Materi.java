package Pertemuan06;
public class Materi {
    private String mataKuliah;
    private String namaMateri;
    private boolean selesai;

    // Constructor
    public Materi(String mataKuliah, String namaMateri) {
        this.mataKuliah = mataKuliah;
        this.namaMateri = namaMateri;
        this.selesai = false;
    }

    // Getter mata kuliah
    public String getMataKuliah() {
        return mataKuliah;
    }

    // Setter mata kuliah
    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    // Getter nama materi
    public String getNamaMateri() {
        return namaMateri;
    }

    // Setter nama materi
    public void setNamaMateri(String namaMateri) {
        this.namaMateri = namaMateri;
    }

    // Getter status selesai
    public boolean isSelesai() {
        return selesai;
    }

    // Setter status selesai
    public void setSelesai(boolean selesai) {
        this.selesai = selesai;
    }
}