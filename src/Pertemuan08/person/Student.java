package Pertemuan08.person;

public class Student extends Person {
    String nim;

    public Student(String nama, int umur, String alamat, String nim) {
        super(nama, umur, alamat);
        this.nim = nim;
    }

    public void infoNim() {
        System.out.println("NIM: " + nim);
    }
}