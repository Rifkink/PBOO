package Pertemuan08.employee;

public class Intern extends Employee {
    String universitas;

    public Intern(String nama, double gaji, String universitas) {
        super(nama, gaji);
        this.universitas = universitas;
    }

    public void infoIntern() {
        System.out.println("Jabatan: Intern");
        System.out.println("Universitas: " + universitas);
    }
}