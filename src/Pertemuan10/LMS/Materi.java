package Pertemuan10.LMS;

public class Materi {

    private String mataKuliah;
    private String namaMateri;
    private boolean selesai;

    protected String kategori;

    public Materi(String mataKuliah, String namaMateri) {
        this.mataKuliah = mataKuliah;
        this.namaMateri = namaMateri;
        this.selesai = false;
        this.kategori = "Materi Pembelajaran";
    }

    // Getter dan Setter
    public String getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public String getNamaMateri() {
        return namaMateri;
    }

    public void setNamaMateri(String namaMateri) {
        this.namaMateri = namaMateri;
    }

    public boolean isSelesai() {
        return selesai;
    }

    public void setSelesai(boolean selesai) {
        this.selesai = selesai;
    }

    public String getKategori() {
        return kategori;
    }

    // Method yang akan di-override subclass
    public void tampilkanDetail() {
        System.out.println("Kategori    : " + kategori);
    }
}