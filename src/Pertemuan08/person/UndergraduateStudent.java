package Pertemuan08.person;

public class UndergraduateStudent extends Student {
    String jurusan;

    public UndergraduateStudent(String nama, int umur, String alamat, String nim, String jurusan) {
        super(nama, umur, alamat, nim);
        this.jurusan = jurusan;
    }

    public void infoS1() {
        System.out.println("Jenjang: S1");
        System.out.println("Jurusan: " + jurusan);
    }
}