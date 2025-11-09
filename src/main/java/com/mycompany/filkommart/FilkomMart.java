/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.filkommart;

/**
 *
 * @author naufa
 */
import java.util.ArrayList;
import java.util.Scanner;

// Class Barang (Blueprint untuk setiap item belanja)
class Barang {
    private String nama;
    private int jumlah;
    private double hargaSatuan;

    // Constructor
    public Barang(String nama, int jumlah, double hargaSatuan) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public double getTotalHarga() {
        return jumlah * hargaSatuan;
    }
}

// Class utama
public class FilkomMart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Barang> daftarBarang = new ArrayList<>();

        System.out.print("Masukkan jumlah barang yang dibeli: ");
        int jumlahBarang = input.nextInt();
        input.nextLine(); // membersihkan buffer

        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = input.nextLine();

            System.out.print("Jumlah satuan: ");
            int jumlah = input.nextInt();

            System.out.print("Harga satuan: ");
            double hargaSatuan = input.nextDouble();
            input.nextLine(); // membersihkan buffer

            // Tambahkan ke daftar barang
            daftarBarang.add(new Barang(nama, jumlah, hargaSatuan));
        }

        // Cetak struk
        System.out.println("\n===== STRUK BELANJA FILKOMMART =====");
        System.out.printf("%-20s %-10s %-15s %-15s\n", "Nama Barang", "Jumlah", "Harga Satuan", "Total Harga");
        System.out.println("---------------------------------------------------------------");

        double totalBelanja = 0;
        for (Barang b : daftarBarang) {
            System.out.printf("%-20s %-10d Rp%-14.2f Rp%-14.2f\n",
                    b.getNama(), b.getJumlah(), b.getHargaSatuan(), b.getTotalHarga());
            totalBelanja += b.getTotalHarga();
        }

        System.out.println("---------------------------------------------------------------");
        System.out.printf("Total Belanja: Rp%.2f\n", totalBelanja);
        System.out.println("Terima kasih telah berbelanja di FilkomMart!");
    }
}

