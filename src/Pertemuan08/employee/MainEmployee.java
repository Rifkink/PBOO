package Pertemuan08.employee;

public class MainEmployee {
    public static void main(String[] args) {
        Manager m = new Manager("Rifki", 9000000);
        Programmer p = new Programmer("Haikal", 6000000);
        Designer d = new Designer("Iyas", 5500000);
        Intern i = new Intern("Fatah", 2000000, "Universitas Esa Unggul");

        System.out.println("=====================================");
        System.out.println("GAJI PEGAWAI UNIVERSITAS ESA UNGGUL");
        System.out.println("=====================================");
        m.tampilkanInfo();
        m.infoJabatan();
        System.out.println("=====================================");
        p.tampilkanInfo();
        p.infoJabatan();
        System.out.println("=====================================");
        d.tampilkanInfo();
        d.infoJabatan();
        System.out.println("=====================================");
        i.tampilkanInfo();
        i.infoIntern();
        System.out.println("=====================================");
    }
}