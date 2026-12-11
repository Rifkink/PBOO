package Pertemuan08.person;

public class GraduateStudent extends Student {
    String programStudi;

    public GraduateStudent(String nama, int umur, String alamat, String nim, String programStudi) {
        super(nama, umur, alamat, nim);
        this.programStudi = programStudi;
    }

    public void infoS2() {
        System.out.println("Jenjang: S2");
        System.out.println("Program Studi: " + programStudi);
    }
}