package Pertemuan08.person;

public class Teacher extends Person {
    String mataPelajaran;

    public Teacher(String nama, int umur, String alamat, String mataPelajaran) {
        super(nama, umur, alamat);
        this.mataPelajaran = mataPelajaran;
    }

    public void infoGuru() {
        System.out.println("Profesi: Guru");
        System.out.println("Mata Pelajaran: " + mataPelajaran);
    }
}