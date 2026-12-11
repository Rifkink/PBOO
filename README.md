# Latihan Pertemuan 11: Exception Handling

---

### 1. Tebak Output (`try`, `catch`, `finally`)

**Output Program:**
```text
A
C
D
E
```

**Penjelasan:**  
Outputnya adalah `A`, `C`, `D`, `E`; baris `"B"` tidak ikut tercetak karena akses `angka[3]` memicu error `ArrayIndexOutOfBoundsException` yang langsung menghentikan sisa kode di blok `try` dan melompat ke blok `catch`, lalu mengeksekusi blok `finally` serta baris terakhir di luar blok.

---

### 2. Identifikasi Nama Class Exception

1. `int hasil = 15 / 0;` Jenis Exception > (**`ArithmeticException`**)
2. `String nama = null; System.out.println(nama.length());` Jenis Exception > (**`NullPointerException`**)
3. `int nilai = Integer.parseInt("sepuluh");` Jenis Exception >  (**`NumberFormatException`**)
4. `int[] data = {1, 2}; System.out.println(data[5]);` Jenis Exception > (**`ArrayIndexOutOfBoundsException`**)

---

### 3. Cari dan Perbaiki Bug

**Penjelasan Kesalahan:**  
Terdapat dua kesalahan utama pada kode tersebut. Kesalahan pertama adalah urutan blok `catch` yang terbalik, di mana `catch (Exception e)` diletakkan di atas `catch (InputMismatchException e)`. Karena `Exception` merupakan induk (*superclass*) dari `InputMismatchException`, semua jenis error akan langsung ditangkap oleh blok pertama sehingga blok `InputMismatchException` di bawahnya menjadi tidak pernah tercapai (*unreachable catch block*) dan memicu *compile-time error*. Kesalahan kedua adalah tidak dibersihkannya buffer `Scanner` saat terjadi salah input. Ketika pengguna memasukkan karakter selain angka, `sc.nextInt()` gagal memprosesnya namun tetap menyisakan input tersebut di dalam memori buffer, sehingga pada perulangan berikutnya program akan terus membaca sisa input yang sama secara berulang tanpa meminta ketikan baru dan menyebabkan *infinite loop*.

**Kode Perbaikan:**
```java
Scanner sc = new Scanner(System.in);

while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (InputMismatchException e) { // 1. Exception spesifik diletakkan di atas
        System.out.println("Harus berupa angka!");
        sc.nextLine(); // 2. Membersihkan input yang salah dari buffer Scanner
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    }
}
```
**Output Program:**
```text
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```
---

### 4. Penggunaan `throw` dan `throws`

**Kode Program:**
```java
package Pertemuan12;

public class Penarikan {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Output Program:**
```text
Error: Saldo tidak mencukupi
```

---

### 5. Praktik Ngoding (`Multi-Catch`, `Loop`, dan `Finally`)

**Kode Program:**
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class PembagianAman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break; // Keluar dari loop jika pembagian berhasil

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                sc.nextLine(); // Membersihkan sisa input yang salah di buffer Scanner

            } catch (ArithmeticException e) {
                System.out.println("Error: Pembagi (b) tidak boleh bernilai 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

**Output Program:**
```text
Masukkan bilangan bulat a: sepuluh
Error: Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan bulat a: 10
Masukkan bilangan bulat b: 0
Error: Pembagi (b) tidak boleh bernilai 0!
--- Proses pengecekan selesai ---
Masukkan bilangan bulat a: 10
Masukkan bilangan bulat b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```
