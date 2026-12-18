package Pertemuan10.LMS;

// Subclass dari Materi
public class MateriTeori extends Materi {

    private int jumlahHalaman;

    public MateriTeori(
        String mataKuliah,
        String namaMateri,
        int jumlahHalaman
    ) {
        super(mataKuliah, namaMateri);

        this.jumlahHalaman = jumlahHalaman;
        this.kategori = "Materi Teori";
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    // Overriding method dari superclass
    @Override
    public void tampilkanDetail() {
        System.out.println("Kategori    : " + kategori);
        System.out.println("Detail      : "
            + jumlahHalaman + " Halaman");
    }
}