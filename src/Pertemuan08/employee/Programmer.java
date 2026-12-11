package Pertemuan08.employee;

public class Programmer extends Employee {
    public Programmer(String nama, double gaji) {
        super(nama, gaji);
    }

    public void infoJabatan() {
        System.out.println("Jabatan: Programmer");
    }
}