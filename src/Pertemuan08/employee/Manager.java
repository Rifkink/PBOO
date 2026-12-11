package Pertemuan08.employee;

public class Manager extends Employee {
    public Manager(String nama, double gaji) {
        super(nama, gaji);
    }

    public void infoJabatan() {
        System.out.println("Jabatan: Manager");
    }
}