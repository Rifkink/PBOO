package Pertemuan08.person;

public class MainPerson {
    public static void main(String[] args) {
        UndergraduateStudent s1 = new UndergraduateStudent(
            "Rifki", 20, "Jakarta", "2024010001", "Informatika"
        );
        GraduateStudent s2 = new GraduateStudent(
            "Haikal", 25, "Bekasi", "2024010002", "Ilmu Komputer"
        );
        Teacher t = new Teacher(
            "Iyas", 35, "Tangerang", "Pemrograman Java"
        );

        System.out.println("=====================================");
        System.out.println("DATA PERSON");
        System.out.println("=====================================");
        System.out.println("\n=== MAHASISWA S1 ===");
        s1.tampilkanInfo();
        s1.infoNim();
        s1.infoS1();
        System.out.println("\n=== MAHASISWA S2 ===");
        s2.tampilkanInfo();
        s2.infoNim();
        s2.infoS2();
        System.out.println("\n=== GURU ===");
        t.tampilkanInfo();
        t.infoGuru();
        System.out.println("=====================================");
    }
}