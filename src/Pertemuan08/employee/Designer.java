package Pertemuan08.employee;

public class Designer extends Employee {
    public Designer(String nama, double gaji) {
        super(nama, gaji);
    }

    public void infoJabatan() {
        System.out.println("Jabatan: Designer");
    }
}