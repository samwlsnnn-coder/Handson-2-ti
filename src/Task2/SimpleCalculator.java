package Task2;

import java.util.Scanner;

public class SimpleCalculator{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA (INTEGER) ===");

        // Input dua angka sebagai Integer (bilangan bulat)
        System.out.print("Masukkan angka pertama: ");
        int angka1 = scanner.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = scanner.nextInt();

        // Operasi Integer (hasilnya selalu integer)
        int hasilTambah = angka1 + angka2;
        int hasilKurang = angka1 - angka2;
        int hasilKali = angka1 * angka2;

        // 1. Penanganan Modulus (Hasil int, periksa pembagi nol)
        String hasilModStr = (angka2 == 0)
                ? "Operasi modulus dengan nol tidak valid"
                : String.valueOf(angka1 % angka2); // Hasilnya otomatis int


        // 2. Penanganan Pembagian (Hasil harus double)
        // Kita harus "cast" salah satu angka ke (double) agar Java melakukan pembagian desimal
        double hasilBagiDouble = (double) angka1 / angka2; // (cth: 5.0 / 2.0 = 2.5) atau (4.0 / 2.0 = 2.0)

        String hasilBagiStr = (angka2 == 0)
                ? "Tidak bisa dibagi dengan nol"                           // Kondisi 1 (Error)
                : (hasilBagiDouble % 1 == 0)                               // Kondisi 2 (Cek apakah bulat)
                ? String.valueOf((int) hasilBagiDouble)                // Hasil jika Kondisi 2 Benar (di-cast ke int)
                : String.valueOf(hasilBagiDouble);                     // Hasil jika Kondisi 2 Salah (biarkan double)


        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + hasilTambah);
        System.out.println("Pengurangan : " + hasilKurang);
        System.out.println("Perkalian   : " + hasilKali);
        System.out.println("Pembagian   : " + hasilBagiStr); // Akan menampilkan "2.5" atau "2" (bukan "2.0")
        System.out.println("Modulus     : " + hasilModStr);

        scanner.close();
    }
}
